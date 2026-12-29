package org.onetech.expense.importer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.common.Categories;
import org.onetech.expense.common.Texts;
import org.onetech.expense.importer.dto.ColumnRef;
import org.onetech.expense.importer.dto.ImportOptions;
import org.onetech.expense.importer.dto.ImportPreview;
import org.onetech.expense.importer.dto.ImportRequest;
import org.onetech.expense.importer.dto.ImportResult;
import org.onetech.expense.importer.dto.ImportValidateRequest;
import org.onetech.expense.importer.dto.ImportValidateResult;
import org.onetech.expense.importer.dto.MappingDto;
import org.onetech.expense.importer.dto.SkippedRow;
import org.onetech.expense.importer.entity.ImportUpload;
import org.onetech.expense.importer.mapper.ImportUploadMapper;
import org.onetech.expense.source.entity.ExpenseSource;
import org.onetech.expense.source.mapper.SourceMapper;
import org.onetech.expense.transaction.dto.TransactionView;
import org.onetech.expense.transaction.entity.ExpenseTransaction;
import org.onetech.expense.transaction.mapper.TransactionMapper;
import org.onetech.expense.transaction.service.TransactionService;
import org.onetech.expense.importer.service.BillParser.ParsedTable;
import org.onetech.expense.importer.service.FileStorage.StoredFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ImportService {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("100000000");
    private static final int MAX_TXS = 200000;
    private static final int BATCH_SIZE = 500;
    private static final Pattern INCOME_RE = Pattern.compile("收入|入账|贷|转入|存入|退款|退货|退回|返现|返还|refund|return|credit", Pattern.CASE_INSENSITIVE);
    private static final Pattern TIME_CELL_RE = Pattern.compile("^(\\d{1,2}):(\\d{1,2})");
    private static final Pattern DATE_PATTERN = Pattern.compile("^(\\d{4})-(\\d{1,2})-(\\d{1,2})(?:\\s+(\\d{1,2}):(\\d{1,2}))?");
    private static final Pattern DATE_COMPACT = Pattern.compile("^(\\d{4})(\\d{2})(\\d{2})(?:\\s*(\\d{1,2}):(\\d{1,2}))?");
    private static final Pattern SERIAL = Pattern.compile("^\\d{5}(\\.\\d+)?$");

    private final BillParser parser;
    private final FileStorage fileStorage;
    private final ImportUploadMapper uploadMapper;
    private final TransactionMapper transactionMapper;
    private final SourceMapper sourceMapper;

    public ImportPreview preview(long userId, MultipartFile file, String text, String name) {
        byte[] bytes;
        String fileName;
        String kind;
        if (file != null && !file.isEmpty()) {
            String original = file.getOriginalFilename();
            fileName = original == null || original.isBlank() ? "账单文件.csv" : Texts.clean(original, 120);
            kind = "file";
            try {
                bytes = file.getBytes();
            } catch (IOException e) {
                throw new BusinessException("文件读取失败，请重新选择文件");
            }
        } else if (text != null && !text.isBlank()) {
            bytes = text.getBytes(StandardCharsets.UTF_8);
            fileName = "粘贴内容.txt";
            kind = "paste";
        } else {
            throw new BusinessException("请选择账单文件或粘贴包含收支记录的内容。");
        }
        StoredFile stored = fileStorage.store(userId, fileName, bytes);
        ParsedTable table;
        try {
            table = parser.parse(bytes);
        } catch (RuntimeException e) {
            fileStorage.delete(stored.relativePath());
            throw e;
        }
        String uploadId = UUID.randomUUID().toString();
        ImportUpload upload = new ImportUpload();
        upload.setId(uploadId);
        upload.setUserId(userId);
        upload.setKind(kind);
        upload.setFileName(fileName);
        upload.setStoredPath(stored.relativePath());
        upload.setFileSize(stored.size());
        uploadMapper.insert(upload);

        String displayName = Texts.clean(name, 80);
        if (displayName.isEmpty()) {
            displayName = "paste".equals(kind) ? "粘贴的内容" : Texts.clean(fileName, 80);
        }
        List<ColumnRef> headers = new ArrayList<>();
        for (int i = 0; i < table.headers().size(); i++) {
            headers.add(new ColumnRef(i, table.headers().get(i)));
        }
        return new ImportPreview(uploadId, displayName, fileName, table.rows().size(), headers,
                table.sampleRows(), table.headerIndex(), table.mapping());
    }

    /**
     * 取消导入：删除预览阶段落盘的文件和上传记录；已提交的上传记录已被消费，调用时自然为空操作。
     */
    public void cancel(long userId, String uploadId) {
        if (uploadId == null || uploadId.isBlank()) {
            return;
        }
        ImportUpload upload = uploadMapper.selectByIdAndUser(uploadId, userId);
        if (upload == null) {
            return;
        }
        fileStorage.delete(upload.getStoredPath());
        uploadMapper.deleteByIdAndUser(upload.getId(), userId);
    }

    public ImportValidateResult validate(long userId, ImportValidateRequest request) {
        ImportUpload upload = requireUpload(userId, request.uploadId());
        ParsedTable table = parser.parse(fileStorage.read(upload.getStoredPath()));
        Evaluation eval = evaluate(userId, table, request.mapping(), request.options());
        List<TransactionView> samples = eval.valid.stream().limit(5).map(this::toView).toList();
        return new ImportValidateResult(eval.valid.size(), eval.duplicates, eval.income,
                eval.skips.stream().limit(30).toList(), samples, eval.errors);
    }

    @Transactional
    public ImportResult commit(long userId, ImportRequest request) {
        ImportUpload upload = requireUpload(userId, request.uploadId());
        ParsedTable table = parser.parse(fileStorage.read(upload.getStoredPath()));
        Evaluation eval = evaluate(userId, table, request.mapping(), request.options());
        if (eval.errors.date() != null) {
            throw new BusinessException(eval.errors.date());
        }
        if (eval.errors.amount() != null) {
            throw new BusinessException(eval.errors.amount());
        }
        if (eval.valid.isEmpty()) {
            throw new BusinessException("没有可导入的记录");
        }
        long existing = transactionMapper.countByUser(userId);
        if (existing + eval.valid.size() > MAX_TXS) {
            throw new BusinessException("记录数量将超过上限 " + MAX_TXS + " 条，请先清理旧数据");
        }
        String sourceName = Texts.clean(request.sourceName(), 80);
        if (sourceName.isEmpty()) {
            sourceName = Texts.clean(upload.getFileName(), 80);
        }
        if (sourceName.isEmpty()) {
            sourceName = "导入的数据";
        }
        ExpenseSource source = new ExpenseSource();
        source.setUserId(userId);
        source.setName(sourceName);
        source.setKind(upload.getKind());
        source.setFileName(upload.getFileName());
        source.setFilePath(upload.getStoredPath());
        source.setFileSize(upload.getFileSize());
        sourceMapper.insert(source);

        LocalDate first = null;
        LocalDate last = null;
        for (ExpenseTransaction tx : eval.valid) {
            tx.setUserId(userId);
            tx.setSourceId(source.getId());
            if (first == null || tx.getTxDate().isBefore(first)) {
                first = tx.getTxDate();
            }
            if (last == null || tx.getTxDate().isAfter(last)) {
                last = tx.getTxDate();
            }
        }
        for (int i = 0; i < eval.valid.size(); i += BATCH_SIZE) {
            transactionMapper.insertBatch(eval.valid.subList(i, Math.min(i + BATCH_SIZE, eval.valid.size())));
        }
        uploadMapper.deleteByIdAndUser(upload.getId(), userId);
        return new ImportResult(source.getId(), eval.valid.size(), eval.duplicates, eval.income,
                eval.skips.size(), table.rows().size(), first.toString(), last.toString());
    }

    public byte[] template() {
        LocalDate today = LocalDate.now();
        String d1 = today.minusDays(1).toString();
        String d2 = today.minusDays(2).toString();
        String csv = "\uFEFF日期,时间,商户,分类,金额,备注,收支类型\r\n"
                + d1 + ",08:12,瑞幸咖啡,餐饮,18.00,拿铁,支出\r\n"
                + d1 + ",12:30,美团外卖,餐饮,35.90,午餐,支出\r\n"
                + d2 + ",19:05,地铁乘车,交通,4.00,,支出\r\n"
                + d2 + ",09:00,某某公司,工资,8000.00,月薪,收入\r\n";
        return csv.getBytes(StandardCharsets.UTF_8);
    }

    @Scheduled(fixedDelay = 3600_000, initialDelay = 3600_000)
    @Transactional
    public void cleanupOldUploads() {
        OffsetDateTime before = OffsetDateTime.now().minusHours(24);
        for (ImportUpload upload : uploadMapper.selectOlderThan(before)) {
            fileStorage.delete(upload.getStoredPath());
            uploadMapper.deleteByIdAndUser(upload.getId(), upload.getUserId());
        }
    }

    private ImportUpload requireUpload(long userId, String uploadId) {
        if (uploadId == null || uploadId.isBlank()) {
            throw new BusinessException("缺少上传记录标识");
        }
        ImportUpload upload = uploadMapper.selectByIdAndUser(uploadId, userId);
        if (upload == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "上传记录不存在或已过期，请重新选择文件");
        }
        return upload;
    }

    private Evaluation evaluate(long userId, ParsedTable table, MappingDto mapping, ImportOptions options) {
        Evaluation eval = new Evaluation();
        eval.errors = checkMapping(table, mapping);
        if (eval.errors.date() != null || eval.errors.amount() != null) {
            return eval;
        }
        boolean negativeIsExpense = options != null && options.negativeIsExpenseOrDefault();
        boolean dedupe = options == null || options.dedupeOrDefault();
        Map<String, Integer> existing = new HashMap<>();
        if (dedupe) {
            for (String key : transactionMapper.selectDedupeKeys(userId)) {
                existing.merge(key, 1, Integer::sum);
            }
        }
        Map<String, Integer> run = new HashMap<>();
        LocalDate today = LocalDate.now();
        int width = table.headers().size();
        List<SkippedRow> skips = new ArrayList<>();
        List<ExpenseTransaction> valid = new ArrayList<>();
        List<List<String>> rows = table.rows();
        for (int idx = 0; idx < rows.size(); idx++) {
            List<String> row = rows.get(idx);
            int line = (table.headerIndex() >= 0 ? table.headerIndex() + 1 : 0) + idx + 1;
            String dateRaw = cell(row, mapping.date(), width);
            DateParts dp = parseDateTime(dateRaw);
            if (dp == null) {
                skips.add(new SkippedRow(line, "日期「" + Texts.clip(dateRaw, 16) + "」无法识别"));
                continue;
            }
            if (dp.date.isAfter(today)) {
                skips.add(new SkippedRow(line, "日期 " + dp.date + " 晚于今天"));
                continue;
            }
            String amountRaw = cell(row, mapping.amount(), width);
            BigDecimal amt = parseAmount(amountRaw);
            if (amt == null) {
                skips.add(new SkippedRow(line, "金额「" + Texts.clip(amountRaw, 16) + "」无法识别"));
                continue;
            }
            if (amt.signum() == 0) {
                skips.add(new SkippedRow(line, "金额为 0"));
                continue;
            }
            String typeVal = mapping.type() == null ? "" : cell(row, mapping.type(), width).trim();
            String rawMerchant = mapping.merchant() == null ? "" : cell(row, mapping.merchant(), width);
            String note = mapping.note() == null ? "" : Texts.clean(cell(row, mapping.note(), width), 60);
            boolean income;
            if (!typeVal.isEmpty()) {
                // 账单自带收支/借贷列时以该列为准：收入、入账、贷、转入、退款等记为收入，其余记为支出
                income = INCOME_RE.matcher(typeVal).find();
            } else if (negativeIsExpense) {
                // 负数是支出（银行/信用卡账单常见）：负数记支出，正数记收入（含退款、工资等入账）
                income = amt.signum() > 0;
            } else {
                income = amt.signum() < 0;
            }
            String txType = income ? Categories.INCOME : Categories.EXPENSE;
            BigDecimal amount = amt.abs().setScale(2, RoundingMode.HALF_UP);
            if (amount.compareTo(MAX_AMOUNT) > 0) {
                skips.add(new SkippedRow(line, "金额 " + amount.toPlainString() + " 超出范围"));
                continue;
            }
            String time = dp.time;
            if (time.isEmpty() && mapping.time() != null) {
                String timeCell = cell(row, mapping.time(), width).trim();
                Matcher matcher = TIME_CELL_RE.matcher(timeCell);
                if (matcher.find()) {
                    int h = Integer.parseInt(matcher.group(1));
                    int mi = Integer.parseInt(matcher.group(2));
                    if (h < 24 && mi < 60) {
                        time = String.format("%02d:%02d", h, mi);
                    }
                }
            }
            String merchant = Texts.clean(rawMerchant, 60);
            if (merchant.isEmpty()) {
                merchant = "未命名商户";
            }
            String category = mapping.category() == null ? "" : CategoryClassifier.mapCategory(txType, cell(row, mapping.category(), width));
            if (category.isEmpty()) {
                category = CategoryClassifier.guessCategory(txType, merchant + " " + note);
            }
            String key = TransactionService.dedupeKey(txType, dp.date.toString(), time, amount, merchant);
            int seen = run.getOrDefault(key, 0);
            run.put(key, seen + 1);
            if (dedupe && seen < existing.getOrDefault(key, 0)) {
                eval.duplicates++;
                continue;
            }
            if (income) {
                eval.income++;
            }
            ExpenseTransaction tx = new ExpenseTransaction();
            tx.setTxDate(dp.date);
            tx.setTxTime(time);
            tx.setTxType(txType);
            tx.setMerchant(merchant);
            tx.setNote(note);
            tx.setCategory(category);
            tx.setAmount(amount);
            tx.setExcluded(false);
            tx.setDedupeKey(key);
            valid.add(tx);
        }
        eval.valid = valid;
        eval.skips = skips;
        return eval;
    }

    private ImportValidateResult.MappingErrors checkMapping(ParsedTable table, MappingDto mapping) {
        int width = table.headers().size();
        String dateErr = mapping == null || mapping.date() == null || mapping.date() < 0 || mapping.date() >= width
                ? "请选择日期列" : null;
        String amountErr = mapping == null || mapping.amount() == null || mapping.amount() < 0 || mapping.amount() >= width
                ? "请选择金额列" : null;
        return new ImportValidateResult.MappingErrors(dateErr, amountErr);
    }

    private TransactionView toView(ExpenseTransaction tx) {
        TransactionView view = new TransactionView();
        view.setId(0);
        view.setDate(tx.getTxDate().toString());
        view.setTime(tx.getTxTime());
        view.setType(tx.getTxType());
        view.setMerchant(tx.getMerchant());
        view.setNote(tx.getNote());
        view.setCategory(tx.getCategory());
        view.setAmount(tx.getAmount());
        view.setExcluded(Boolean.TRUE.equals(tx.getExcluded()));
        view.setSourceId(null);
        view.setSourceName("");
        return view;
    }

    private static String cell(List<String> row, Integer index, int width) {
        if (index == null || index < 0 || index >= width) {
            return "";
        }
        return index < row.size() ? row.get(index) : "";
    }

    static BigDecimal parseAmount(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            return null;
        }
        boolean negative = false;
        if (s.startsWith("(") && s.endsWith(")")) {
            negative = true;
            s = s.substring(1, s.length() - 1);
        }
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch >= '０' && ch <= '９') {
                sb.append((char) ('0' + (ch - '０')));
            } else {
                sb.append(ch);
            }
        }
        // 兼容信用卡账单的「币种+金额」写法：如 CNY 35.00 / -CNY 72.50 / 12.34 USD / (CNY 72.50)
        s = sb.toString()
                .replaceAll("(?i)[a-z]", "")
                .replaceAll("人民币|美元|港币|日元|欧元|英镑", "")
                .replaceAll("[¥￥$€£,，\\s/元]", "");
        if (s.indexOf('-') >= 0 || s.indexOf('−') >= 0 || s.indexOf('－') >= 0) {
            negative = true;
        }
        s = s.replaceAll("[-−－+]", "");
        if (!s.matches("\\d+(\\.\\d+)?")) {
            return null;
        }
        BigDecimal value = new BigDecimal(s);
        return negative ? value.negate() : value;
    }

    static DateParts parseDateTime(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            return null;
        }
        if (SERIAL.matcher(s).matches()) {
            double serial = Double.parseDouble(s);
            LocalDate date = LocalDate.of(1899, 12, 30).plusDays((long) Math.floor(serial));
            return new DateParts(date, "");
        }
        String normalized = s.replaceAll("[年月/.]", "-").replace("日", "").replace('T', ' ');
        Matcher matcher = DATE_PATTERN.matcher(normalized);
        if (!matcher.find()) {
            matcher = DATE_COMPACT.matcher(normalized);
            if (!matcher.find()) {
                return null;
            }
        }
        int year = Integer.parseInt(matcher.group(1));
        int month = Integer.parseInt(matcher.group(2));
        int day = Integer.parseInt(matcher.group(3));
        Integer hour = matcher.group(4) == null ? null : Integer.parseInt(matcher.group(4));
        int minute = matcher.group(5) == null ? 0 : Integer.parseInt(matcher.group(5));
        if (month < 1 || month > 12 || day < 1 || day > 31 || (hour != null && (hour > 23 || minute > 59))) {
            return null;
        }
        try {
            LocalDate date = LocalDate.of(year, month, day);
            String time = hour == null ? "" : String.format("%02d:%02d", hour, minute);
            return new DateParts(date, time);
        } catch (DateTimeException e) {
            return null;
        }
    }

    record DateParts(LocalDate date, String time) {
    }

    private static class Evaluation {
        List<ExpenseTransaction> valid = List.of();
        int duplicates;
        int income;
        List<SkippedRow> skips = List.of();
        ImportValidateResult.MappingErrors errors = new ImportValidateResult.MappingErrors(null, null);
    }
}
