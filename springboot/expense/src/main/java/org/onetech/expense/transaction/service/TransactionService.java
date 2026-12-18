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
                                            int page, int size) {
        int safePage = Math.max(page, 1);
        int safeSize = Math.min(Math.max(size, 1), 200);
        String cat = category == null || category.isBlank() || "all".equals(category) ? null : category.trim();
        String kw = keyword == null || keyword.isBlank() ? null : keyword.trim();
        long total = transactionMapper.countPage(userId, from, to, cat, kw);
        List<TransactionView> records = transactionMapper.selectPage(userId, from, to, cat, kw, safeSize, (long) (safePage - 1) * safeSize);
        BigDecimal sum = transactionMapper.sumPage(userId, from, to, cat, kw);
        if (sum == null) {
            sum = BigDecimal.ZERO;
        }
        return new PageResult<>(records, total, safePage, safeSize, (long) safePage * safeSize < total,
                sum.setScale(2, RoundingMode.HALF_UP));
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
        if (!Categories.isValid(request.category())) {
            throw new BusinessException("请选择分类");
        }
        BigDecimal amount = normalizeAmount(request.amount());

        ExpenseSource manual = findOrCreateManualSource(userId);
        ExpenseTransaction tx = new ExpenseTransaction();
        tx.setUserId(userId);
        tx.setSourceId(manual.getId());
        tx.setTxDate(request.date());
        tx.setTxTime(time);
        tx.setMerchant(merchant);
        tx.setNote(note);
        tx.setCategory(request.category());
        tx.setAmount(amount);
        tx.setDedupeKey(dedupeKey(request.date().toString(), time, amount, merchant));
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
            if (!Categories.isValid(request.category())) {
                throw new BusinessException("分类不合法");
            }
            patch.setCategory(request.category());
            changed = true;
        }
        if (request.amount() != null) {
            patch.setAmount(normalizeAmount(request.amount()));
            changed = true;
        }
        if (!changed) {
            return transactionMapper.selectViewByIdAndUser(id, userId);
        }
        LocalDate date = patch.getTxDate() != null ? patch.getTxDate() : existing.getTxDate();
        String time = patch.getTxTime() != null ? patch.getTxTime() : existing.getTxTime();
        String merchant = patch.getMerchant() != null ? patch.getMerchant() : existing.getMerchant();
        BigDecimal amount = patch.getAmount() != null ? patch.getAmount() : existing.getAmount();
        patch.setDedupeKey(dedupeKey(date.toString(), time, amount, merchant));
        transactionMapper.updateSelective(patch);
        return transactionMapper.selectViewByIdAndUser(id, userId);
    }

    public void delete(long userId, long id) {
        if (transactionMapper.deleteByIdAndUser(id, userId) == 0) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "记录不存在");
        }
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

    public static String dedupeKey(String date, String time, BigDecimal amount, String merchant) {
        return date + "|" + (time == null ? "" : time) + "|"
                + amount.setScale(2, RoundingMode.HALF_UP).toPlainString() + "|" + (merchant == null ? "" : merchant);
    }
}
