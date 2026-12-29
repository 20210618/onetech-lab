package org.onetech.expense.transaction.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.common.Categories;
import org.onetech.expense.common.PageResult;
import org.onetech.expense.common.Texts;
import org.onetech.expense.source.entity.ExpenseSource;
import org.onetech.expense.source.mapper.SourceMapper;
import org.onetech.expense.transaction.dto.TransactionRequest;
import org.onetech.expense.transaction.dto.TransactionView;
import org.onetech.expense.transaction.entity.ExpenseTransaction;
import org.onetech.expense.transaction.mapper.TransactionMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("100000000");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01]\\d|2[0-3]):[0-5]\\d$");

    private final TransactionMapper transactionMapper;
    private final SourceMapper sourceMapper;

    public PageResult<TransactionView> list(long userId, LocalDate from, LocalDate to, String category, String keyword,
                                            String type, int page, int size) {
        int safePage = Math.max(page, 1);
        int safeSize = Math.min(Math.max(size, 1), 200);
        String cat = category == null || category.isBlank() || "all".equals(category) ? null : category.trim();
        String kw = keyword == null || keyword.isBlank() ? null : keyword.trim();
        String filterType = normalizeFilterType(type);
        long total = transactionMapper.countPage(userId, from, to, cat, kw, filterType);
        List<TransactionView> records = transactionMapper.selectPage(userId, from, to, cat, kw, filterType,
                safeSize, (long) (safePage - 1) * safeSize);
        BigDecimal expenseSum = Categories.INCOME.equals(filterType)
                ? BigDecimal.ZERO : transactionMapper.sumPage(userId, from, to, cat, kw, Categories.EXPENSE);
        BigDecimal incomeSum = Categories.EXPENSE.equals(filterType)
                ? BigDecimal.ZERO : transactionMapper.sumPage(userId, from, to, cat, kw, Categories.INCOME);
        expenseSum = scale2(expenseSum);
        incomeSum = scale2(incomeSum);
        BigDecimal net = scale2(incomeSum.subtract(expenseSum));
        return new PageResult<>(records, total, safePage, safeSize, (long) safePage * safeSize < total,
                expenseSum, incomeSum, net);
    }

    @Transactional
    public TransactionView create(long userId, TransactionRequest request) {
        if (request.date() == null) {
            throw new BusinessException("请选择日期");
        }
        validateDate(request.date());
        String time = normalizeTime(request.time());
        String merchant = Texts.clean(request.merchant(), 60);
        if (merchant.isEmpty()) {
            throw new BusinessException("请填写商户或描述");
        }
        String note = Texts.clean(request.note(), 60);
        String type = Categories.normalizeType(request.type());
        if (!Categories.isValid(type, request.category())) {
            throw new BusinessException("请选择分类");
        }
        BigDecimal amount = normalizeAmount(request.amount());

        ExpenseSource manual = findOrCreateManualSource(userId);
        ExpenseTransaction tx = new ExpenseTransaction();
        tx.setUserId(userId);
        tx.setSourceId(manual.getId());
        tx.setTxDate(request.date());
        tx.setTxTime(time);
        tx.setTxType(type);
        tx.setMerchant(merchant);
        tx.setNote(note);
        tx.setCategory(request.category());
        tx.setAmount(amount);
        tx.setExcluded(Boolean.TRUE.equals(request.excluded()));
        tx.setDedupeKey(dedupeKey(type, request.date().toString(), time, amount, merchant));
        transactionMapper.insert(tx);
        return transactionMapper.selectViewByIdAndUser(tx.getId(), userId);
    }

    @Transactional
    public TransactionView update(long userId, long id, TransactionRequest request) {
        ExpenseTransaction existing = transactionMapper.selectByIdAndUser(id, userId);
        if (existing == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "记录不存在");
        }
        ExpenseTransaction patch = new ExpenseTransaction();
        patch.setId(id);
        patch.setUserId(userId);
        boolean changed = false;
        String nextType = existing.getTxType() == null ? Categories.EXPENSE : existing.getTxType();
        if (request.type() != null) {
            nextType = Categories.normalizeType(request.type());
            patch.setTxType(nextType);
            changed = true;
        }
        if (request.date() != null) {
            validateDate(request.date());
            patch.setTxDate(request.date());
            changed = true;
        }
        if (request.time() != null) {
            patch.setTxTime(normalizeTime(request.time()));
            changed = true;
        }
        if (request.merchant() != null) {
            String merchant = Texts.clean(request.merchant(), 60);
            if (merchant.isEmpty()) {
                throw new BusinessException("商户不能为空");
            }
            patch.setMerchant(merchant);
            changed = true;
        }
        if (request.note() != null) {
            patch.setNote(Texts.clean(request.note(), 60));
            changed = true;
        }
        if (request.category() != null) {
            if (!Categories.isValid(nextType, request.category())) {
                throw new BusinessException("分类不合法");
            }
            patch.setCategory(request.category());
            changed = true;
        } else if (request.type() != null && !Categories.isValid(nextType, existing.getCategory())) {
            throw new BusinessException("分类与收支类型不匹配，请同时选择分类");
        }
        if (request.amount() != null) {
            patch.setAmount(normalizeAmount(request.amount()));
            changed = true;
        }
        if (request.excluded() != null) {
            patch.setExcluded(request.excluded());
            changed = true;
        }
        if (!changed) {
            return transactionMapper.selectViewByIdAndUser(id, userId);
        }
        LocalDate date = patch.getTxDate() != null ? patch.getTxDate() : existing.getTxDate();
        String time = patch.getTxTime() != null ? patch.getTxTime() : existing.getTxTime();
        String merchant = patch.getMerchant() != null ? patch.getMerchant() : existing.getMerchant();
        BigDecimal amount = patch.getAmount() != null ? patch.getAmount() : existing.getAmount();
        patch.setDedupeKey(dedupeKey(nextType, date.toString(), time, amount, merchant));
        transactionMapper.updateSelective(patch);
        return transactionMapper.selectViewByIdAndUser(id, userId);
    }

    public void delete(long userId, long id) {
        if (transactionMapper.deleteByIdAndUser(id, userId) == 0) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "记录不存在");
        }
    }

    private String normalizeFilterType(String type) {
        if (type == null || type.isBlank() || "all".equalsIgnoreCase(type.trim())) {
            return null;
        }
        return Categories.normalizeType(type);
    }

    private ExpenseSource findOrCreateManualSource(long userId) {
        ExpenseSource manual = sourceMapper.selectByUserAndKind(userId, "manual");
        if (manual != null) {
            return manual;
        }
        ExpenseSource created = new ExpenseSource();
        created.setUserId(userId);
        created.setName("手动记录");
        created.setKind("manual");
        sourceMapper.insert(created);
        return created;
    }

    private void validateDate(LocalDate date) {
        if (date.isAfter(LocalDate.now())) {
            throw new BusinessException("日期不能晚于今天");
        }
    }

    public static String normalizeTime(String raw) {
        if (raw == null) {
            return "";
        }
        String time = raw.trim();
        if (time.isEmpty()) {
            return "";
        }
        if (!TIME_PATTERN.matcher(time).matches()) {
            throw new BusinessException("时间格式应为 HH:mm");
        }
        return time;
    }

    public static BigDecimal normalizeAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("金额需要是大于 0 的数字");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new BusinessException("金额超出范围");
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static String dedupeKey(String type, String date, String time, BigDecimal amount, String merchant) {
        String txType = type == null || type.isBlank() ? Categories.EXPENSE : type;
        return txType + "|" + date + "|" + (time == null ? "" : time) + "|"
                + amount.setScale(2, RoundingMode.HALF_UP).toPlainString() + "|" + (merchant == null ? "" : merchant);
    }

    private static BigDecimal scale2(BigDecimal value) {
        if (value == null) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
