package org.onetech.expense.export.service;

import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;
import org.onetech.expense.budget.mapper.BudgetMapper;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.source.dto.SourceView;
import org.onetech.expense.source.mapper.SourceMapper;
import org.onetech.expense.transaction.dto.ExportRow;
import org.onetech.expense.transaction.mapper.TransactionMapper;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExportService {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    private final TransactionMapper transactionMapper;
    private final SourceMapper sourceMapper;
    private final BudgetMapper budgetMapper;

    public record ExportPayload(String fileName, String contentType, byte[] bytes) {
    }

    public ExportPayload export(long userId, String format, LocalDate from, LocalDate to) {
        String fmt = format == null || format.isBlank() ? "csv" : format.trim().toLowerCase();
        if (!fmt.equals("csv") && !fmt.equals("json")) {
            throw new BusinessException("导出格式只支持 csv 或 json");
        }
        LocalDate today = LocalDate.now();
        if (fmt.equals("csv")) {
            return new ExportPayload("收支账本-" + today + ".csv", "text/csv;charset=UTF-8", csv(userId, from, to));
        }
        return new ExportPayload("收支账本-" + today + ".json", "application/json;charset=UTF-8", json(userId, from, to));
    }

    private byte[] csv(long userId, LocalDate from, LocalDate to) {
        List<ExportRow> rows = transactionMapper.selectExportRows(userId, from, to);
        StringWriter writer = new StringWriter();
        writer.write("\uFEFF");
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader("日期", "时间", "类型", "商户", "分类", "金额", "备注", "来源")
                .build();
        try (CSVPrinter printer = new CSVPrinter(writer, format)) {
            for (ExportRow row : rows) {
                printer.printRecord(row.getDate(), row.getTime(), typeLabel(row.getType()), row.getMerchant(), row.getCategory(),
                        row.getAmount() == null ? "0.00" : row.getAmount().setScale(2, RoundingMode.HALF_UP).toPlainString(),
                        row.getNote(), row.getSourceName());
            }
        } catch (IOException e) {
            throw new BusinessException("导出失败，请稍后重试");
        }
        return writer.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    private static String typeLabel(String type) {
        return "income".equals(type) ? "收入" : "支出";
    }

    private byte[] json(long userId, LocalDate from, LocalDate to) {
        BigDecimal budget = budgetMapper.selectMonthlyAmount(userId);
        List<SourceView> sources = sourceMapper.selectByUserWithStats(userId);
        List<ExportRow> rows = transactionMapper.selectExportRows(userId, from, to);

        Map<String, Object> root = new LinkedHashMap<>();
        root.put("exportedAt", Instant.now().toString());
        root.put("budget", budget == null ? BigDecimal.ZERO : budget);
        List<Map<String, Object>> sourceList = new ArrayList<>();
        for (SourceView source : sources) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", source.getId());
            item.put("name", source.getName());
            item.put("kind", source.getKind());
            item.put("count", source.getCount());
            item.put("firstDate", source.getFirstDate());
            item.put("lastDate", source.getLastDate());
            item.put("importedAt", source.getImportedAt() == null ? null : source.getImportedAt().toString());
            item.put("fileName", source.getFileName());
            item.put("fileSize", source.getFileSize());
            sourceList.add(item);
        }
        root.put("sources", sourceList);
        List<Map<String, Object>> txList = new ArrayList<>();
        for (ExportRow row : rows) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", row.getDate());
            item.put("time", row.getTime());
            item.put("type", row.getType() == null ? "expense" : row.getType());
            item.put("merchant", row.getMerchant());
            item.put("note", row.getNote());
            item.put("category", row.getCategory());
            item.put("amount", row.getAmount());
            item.put("sourceName", row.getSourceName());
            txList.add(item);
        }
        root.put("transactions", txList);
        try {
            return JSON.writeValueAsBytes(root);
        } catch (Exception e) {
            throw new BusinessException("导出失败，请稍后重试");
        }
    }
}
