package org.onetech.expense.importer.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.importer.dto.MappingDto;
import tools.jackson.databind.json.JsonMapper;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 账单解析：编码识别、分隔符检测、CSV/JSON 表格化、表头定位与字段映射猜测。
 */
@Component
public class BillParser {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    private static final Pattern HEAD_RE = Pattern.compile("日期|时间|date|time|金额|amount|商户|对方|商品|描述|说明|备注|分类|类别|类目|收.?支|借贷|摘要|交易", Pattern.CASE_INSENSITIVE);
    private static final Pattern DATE_RE = Pattern.compile("日期|时间|date|time", Pattern.CASE_INSENSITIVE);
    private static final Pattern PRIMARY_DATE_RE = Pattern.compile("交易日期|交易日|交易时间|消费日期|trans.*date|t[\\s-]*date", Pattern.CASE_INSENSITIVE);
    private static final Pattern TIME_RE = Pattern.compile("^时间$|^时刻$|^time$", Pattern.CASE_INSENSITIVE);
    private static final Pattern AMOUNT_RE = Pattern.compile("金额|amount|发生额|价格|price|支出", Pattern.CASE_INSENSITIVE);
    private static final Pattern SETTLE_AMOUNT_RE = Pattern.compile("入账金额|记账金额|结算金额|还款金额|sett.*amt|settle", Pattern.CASE_INSENSITIVE);
    private static final Pattern MERCHANT_RE = Pattern.compile("商户|商家|对方|收款|名称|商品|描述|说明|摘要|merchant|description|counterparty|payee", Pattern.CASE_INSENSITIVE);
    private static final Pattern CATEGORY_RE = Pattern.compile("交易分类|分类|类别|类目|category", Pattern.CASE_INSENSITIVE);
    private static final Pattern TYPE_RE = Pattern.compile("收\\s*\\/?\\s*支|收支|借贷|收付|方向|^type$", Pattern.CASE_INSENSITIVE);
    private static final Pattern NOTE_RE = Pattern.compile("备注|附言|摘要|note|remark|memo", Pattern.CASE_INSENSITIVE);
    private static final Pattern HEADER_WORD_RE = Pattern.compile(
            "日期|时间|金额|币种|描述|摘要|卡号|商户|备注|分类|收支|借贷|余额|date|time|amount|amt|curr|description|card|merchant|category|note|balance|debit|credit",
            Pattern.CASE_INSENSITIVE);

    public record ParsedTable(List<String> headers, List<List<String>> rows, int headerIndex,
                              MappingDto mapping, List<List<String>> sampleRows) {
    }

    public ParsedTable parse(byte[] bytes) {
        String text = decode(bytes).trim();
        if (text.isEmpty()) {
            throw new BusinessException("内容是空的，请选择或粘贴包含收支记录的内容。");
        }
        List<List<String>> rawRows;
        if (text.startsWith("[") || text.startsWith("{")) {
            rawRows = parseJsonRows(text);
        } else {
            rawRows = parseDelimited(text, detectDelimiter(text));
        }
        return buildTable(rawRows);
    }

    private static String decode(byte[] bytes) {
        String text;
        try {
            text = StandardCharsets.UTF_8.newDecoder()
                    .onMalformedInput(CodingErrorAction.REPORT)
                    .onUnmappableCharacter(CodingErrorAction.REPORT)
                    .decode(ByteBuffer.wrap(bytes))
                    .toString();
        } catch (CharacterCodingException e) {
            text = new String(bytes, Charset.forName("GBK"));
        }
        if (text.startsWith("\uFEFF")) {
            text = text.substring(1);
        }
        return text;
    }

    private List<List<String>> parseJsonRows(String text) {
        Object parsed;
        try {
            parsed = JSON.readValue(text, Object.class);
        } catch (Exception e) {
            throw new BusinessException("JSON 格式有误，请确认文件完整。");
        }
        List<?> list = null;
        if (parsed instanceof List<?> root) {
            list = root;
        } else if (parsed instanceof Map<?, ?> map) {
            for (String key : List.of("transactions", "records", "data", "items")) {
                if (map.get(key) instanceof List<?> arr) {
                    list = arr;
                    break;
                }
            }
            if (list == null) {
                throw new BusinessException("JSON 需要是记录数组，或包含 transactions / records 数组的对象。");
            }
        } else {
            throw new BusinessException("JSON 需要是记录数组，或包含 transactions / records 数组的对象。");
        }
        if (list.isEmpty()) {
            throw new BusinessException("JSON 里没有记录。");
        }
        List<List<String>> rows = new ArrayList<>();
        Object first = list.getFirst();
        if (first instanceof List<?>) {
            for (Object item : list) {
                List<String> cells = new ArrayList<>();
                if (item instanceof List<?> arr) {
                    for (Object cell : arr) {
                        cells.add(cell == null ? "" : String.valueOf(cell));
                    }
                }
                rows.add(cells);
            }
            return rows;
        }
        if (!(first instanceof Map<?, ?>)) {
            throw new BusinessException("JSON 需要是记录数组，或包含 transactions / records 数组的对象。");
        }
        Set<String> keys = new LinkedHashSet<>();
        for (Object item : list) {
            if (item instanceof Map<?, ?> map) {
                for (Object k : map.keySet()) {
                    keys.add(String.valueOf(k));
                }
            }
        }
        if (keys.isEmpty()) {
            throw new BusinessException("JSON 里没有记录。");
        }
        List<String> keyList = new ArrayList<>(keys);
        rows.add(keyList);
        for (Object item : list) {
            List<String> cells = new ArrayList<>();
            Map<?, ?> map = item instanceof Map<?, ?> m ? m : Map.of();
            for (String key : keyList) {
                Object value = map.get(key);
                if (value == null) {
                    cells.add("");
                } else if (value instanceof Map<?, ?> || value instanceof List<?>) {
                    cells.add(JSON.writeValueAsString(value));
                } else {
                    cells.add(String.valueOf(value));
                }
            }
            rows.add(cells);
        }
        return rows;
    }

    private static char detectDelimiter(String text) {
        List<String> lines = new ArrayList<>();
        for (String line : text.split("\\r\\n|\\n|\\r")) {
            if (!line.isBlank()) {
                lines.add(line);
            }
            if (lines.size() >= 30) {
                break;
            }
        }
        char best = ',';
        int bestScore = 0;
        for (char candidate : new char[]{',', '\t', ';', '，'}) {
            List<Integer> pos = new ArrayList<>();
            for (String line : lines) {
                int count = countOutsideQuotes(line, candidate);
                if (count > 0) {
                    pos.add(count);
                }
            }
            if (pos.isEmpty()) {
                continue;
            }
            Collections.sort(pos);
            int mode = pos.get(pos.size() / 2);
            long freq = pos.stream().filter(x -> x == mode).count();
            int score = (int) (freq * 10 + Math.min(mode, 20));
            if (score > bestScore) {
                bestScore = score;
                best = candidate;
            }
        }
        return best;
    }

    private static int countOutsideQuotes(String line, char delimiter) {
        int count = 0;
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                quoted = !quoted;
            } else if (!quoted && ch == delimiter) {
                count++;
            }
        }
        return count;
    }

    private static List<List<String>> parseDelimited(String text, char delimiter) {
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(delimiter)
                .setQuote('"')
                .setIgnoreEmptyLines(true)
                .setIgnoreSurroundingSpaces(true)
                .setTrim(true)
                .build();
        try (CSVParser parser = CSVParser.parse(text, format)) {
            List<List<String>> rows = new ArrayList<>();
            for (CSVRecord record : parser) {
                List<String> cells = new ArrayList<>();
                for (int i = 0; i < record.size(); i++) {
                    cells.add(record.get(i).trim());
                }
                if (cells.stream().anyMatch(c -> !c.isEmpty())) {
                    rows.add(cells);
                }
            }
            return rows;
        } catch (Exception e) {
            throw new BusinessException("文件无法解析，请确认是 CSV、TSV 或 JSON 格式。");
        }
    }

    private ParsedTable buildTable(List<List<String>> rawRows) {
        List<List<String>> rows = new ArrayList<>();
        for (List<String> raw : rawRows) {
            List<String> cells = new ArrayList<>();
            for (String cell : raw) {
                cells.add(cell == null ? "" : cell.trim());
            }
            if (cells.stream().anyMatch(c -> !c.isEmpty())) {
                rows.add(cells);
            }
        }
        if (rows.isEmpty()) {
            throw new BusinessException("没有在文件里找到数据行，请确认文件内容。");
        }
        int width = rows.stream().mapToInt(List::size).max().orElse(0);
        int headerIndex = -1;
        int bestScore = 0;
        int limit = Math.min(rows.size(), 30);
        for (int i = 0; i < limit; i++) {
            List<String> row = rows.get(i);
            long nonEmpty = row.stream().filter(c -> !c.isEmpty()).count();
            if (nonEmpty < 2) {
                continue;
            }
            int score = 0;
            for (String cell : row) {
                if (HEAD_RE.matcher(cell).find()) {
                    score++;
                }
            }
            if (score > bestScore) {
                bestScore = score;
                headerIndex = i;
            }
        }
        List<String> headers = new ArrayList<>();
        if (headerIndex >= 0) {
            List<String> head = rows.get(headerIndex);
            for (int i = 0; i < width; i++) {
                String h = i < head.size() ? head.get(i) : "";
                h = h.isBlank() ? "" : h.replaceAll("\\s+", " ").trim();
                headers.add(h.isBlank() ? "列 " + (i + 1) : h);
            }
        } else {
            for (int i = 0; i < width; i++) {
                headers.add("列 " + (i + 1));
            }
        }
        String headerKey = headerIndex >= 0 ? String.join("\u0001", rows.get(headerIndex)) : null;
        List<List<String>> data = new ArrayList<>();
        int start = headerIndex >= 0 ? headerIndex + 1 : 0;
        for (int i = start; i < rows.size(); i++) {
            List<String> row = rows.get(i);
            if (headerKey != null && String.join("\u0001", row).equals(headerKey)) {
                continue;
            }
            // 跳过双语表头的第二行（如纯英文表头 T Date / P Date / Description / Sett Amt/Curr）
            if (headerIndex >= 0 && looksLikeHeaderRow(row)) {
                continue;
            }
            List<String> padded = new ArrayList<>(row);
            while (padded.size() < width) {
                padded.add("");
            }
            data.add(padded);
        }
        if (data.isEmpty()) {
            throw new BusinessException("没有在文件里找到数据行，请确认文件内容。");
        }
        MappingDto mapping = guessMapping(headers);
        List<List<String>> samples = new ArrayList<>(data.subList(0, Math.min(5, data.size())));
        return new ParsedTable(headers, data, headerIndex, mapping, samples);
    }

    private MappingDto guessMapping(List<String> headers) {
        Integer date = find(headers, PRIMARY_DATE_RE);
        if (date == null) {
            date = find(headers, DATE_RE);
        }
        // 信用卡账单常同时有「交易金额」和「入账/结算金额」两列：优先入账金额，保证统计口径统一为记账币种
        Integer amount = find(headers, SETTLE_AMOUNT_RE);
        if (amount == null) {
            amount = find(headers, AMOUNT_RE);
        }
        return new MappingDto(
                date,
                find(headers, TIME_RE),
                amount,
                find(headers, MERCHANT_RE),
                find(headers, CATEGORY_RE),
                find(headers, TYPE_RE),
                find(headers, NOTE_RE)
        );
    }

    private boolean looksLikeHeaderRow(List<String> row) {
        long nonEmpty = 0;
        long headerHits = 0;
        for (String cell : row) {
            if (cell.isBlank()) {
                continue;
            }
            nonEmpty++;
            if (HEADER_WORD_RE.matcher(cell).find()) {
                headerHits++;
            }
        }
        return nonEmpty >= 2 && headerHits == nonEmpty;
    }

    private Integer find(List<String> headers, Pattern pattern) {
        for (int i = 0; i < headers.size(); i++) {
            if (pattern.matcher(headers.get(i)).find()) {
                return i;
            }
        }
        return null;
    }
}
