package org.onetech.expense;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class ImportApiTest extends AbstractApiTest {

    private static final List<String> MAPPING_KEYS = List.of("date", "time", "amount", "merchant", "category", "type", "note");

    private byte[] resource(String name) throws Exception {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(name)) {
            if (in == null) {
                throw new IllegalStateException("缺少测试文件: " + name);
            }
            return in.readAllBytes();
        }
    }

    private Resp previewFile(String token, String name, byte[] bytes) throws Exception {
        MockMultipartFile file = new MockMultipartFile("file", name, "application/octet-stream", bytes);
        return call(multipart("/api/imports/preview").file(file), token);
    }

    private Resp previewText(String token, String text, String name) throws Exception {
        var builder = multipart("/api/imports/preview").param("text", text);
        if (name != null) {
            builder.param("name", name);
        }
        return call(builder, token);
    }

    private Map<String, Object> mappingOf(Map<String, Object> previewData) {
        Map<String, Object> src = map(previewData.get("mapping"));
        Map<String, Object> mapping = new LinkedHashMap<>();
        for (String key : MAPPING_KEYS) {
            mapping.put(key, src.get(key));
        }
        return mapping;
    }

    private Map<String, Object> request(Object uploadId, Map<String, Object> mapping, boolean negative, boolean dedupe, String sourceName) {
        Map<String, Object> req = new LinkedHashMap<>();
        req.put("uploadId", uploadId);
        req.put("mapping", mapping);
        Map<String, Object> options = new LinkedHashMap<>();
        options.put("negativeIsExpense", negative);
        options.put("dedupe", dedupe);
        req.put("options", options);
        if (sourceName != null) {
            req.put("sourceName", sourceName);
        }
        return req;
    }

    private Resp validate(String token, Object uploadId, Map<String, Object> mapping, boolean negative, boolean dedupe) throws Exception {
        return call(post("/api/imports/preview/validate").contentType("application/json")
                .content(json(request(uploadId, mapping, negative, dedupe, null))), token);
    }

    private Resp commit(String token, Object uploadId, Map<String, Object> mapping, boolean negative, boolean dedupe, String sourceName) throws Exception {
        return call(post("/api/imports").contentType("application/json")
                .content(json(request(uploadId, mapping, negative, dedupe, sourceName))), token);
    }

    private static int intOf(Map<String, Object> map, String key) {
        return ((Number) map.get(key)).intValue();
    }

    @Test
    @SuppressWarnings("unchecked")
    void wechatBillPreviewValidateCommitAndDuplicates() throws Exception {
        String token = registerAndLogin("importer");
        byte[] original = resource("wechat.csv");

        Resp pv = previewFile(token, "wechat.csv", original);
        assertEquals(200, pv.status(), pv.raw());
        Map<String, Object> preview = pv.data();
        Object uploadId = preview.get("uploadId");
        assertTrue(uploadId != null && !String.valueOf(uploadId).isBlank());
        assertEquals("wechat.csv", preview.get("fileName"));
        assertEquals("wechat.csv", preview.get("name"));
        assertEquals(8, intOf(preview, "totalRows"));
        assertEquals(11, list(preview.get("headers")).size());
        assertEquals(5, list(preview.get("sampleRows")).size());

        Map<String, Object> mapping = mappingOf(preview);
        assertEquals(0, ((Number) mapping.get("date")).intValue());
        assertNull(mapping.get("time"));
        assertEquals(5, ((Number) mapping.get("amount")).intValue());
        assertEquals(2, ((Number) mapping.get("merchant")).intValue());
        assertNull(mapping.get("category"));
        assertEquals(4, ((Number) mapping.get("type")).intValue());
        assertEquals(10, ((Number) mapping.get("note")).intValue());

        Resp v = validate(token, uploadId, mapping, false, true);
        assertEquals(200, v.status(), v.raw());
        assertEquals(5, intOf(v.data(), "validCount"));
        assertEquals(1, intOf(v.data(), "income"));
        assertEquals(0, intOf(v.data(), "duplicates"));
        List<Object> skips = list(v.data().get("skips"));
        assertEquals(2, skips.size());
        String skipText = skips.toString();
        assertTrue(skipText.contains("无法识别"), skipText);
        assertTrue(skipText.contains("金额为 0"), skipText);
        Map<String, Object> errors = map(v.data().get("errors"));
        assertNull(errors.get("date"));
        assertNull(errors.get("amount"));

        List<Object> samples = list(v.data().get("samples"));
        assertEquals(5, samples.size());
        assertEquals("餐饮", map(samples.get(0)).get("category"));
        assertEquals("餐饮", map(samples.get(1)).get("category"));
        assertEquals("交通", map(samples.get(2)).get("category"));
        assertEquals("购物", map(samples.get(3)).get("category"));
        assertEquals("其他", map(samples.get(4)).get("category"));

        Resp committed = commit(token, uploadId, mapping, false, true, "微信账单");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(5, intOf(committed.data(), "imported"));
        assertEquals(0, intOf(committed.data(), "duplicates"));
        assertEquals(1, intOf(committed.data(), "income"));
        assertEquals(2, intOf(committed.data(), "skipped"));
        assertEquals(8, intOf(committed.data(), "total"));
        assertEquals("2026-12-11", committed.data().get("firstDate"));
        assertEquals("2026-12-14", committed.data().get("lastDate"));
        long sourceId = ((Number) committed.data().get("sourceId")).longValue();

        Resp sources = call(get("/api/sources"), token);
        List<Object> sourceList = list(sources.body().get("data"));
        assertEquals(1, sourceList.size());
        Map<String, Object> source = map(sourceList.get(0));
        assertEquals("微信账单", source.get("name"));
        assertEquals("file", source.get("kind"));
        assertEquals(5, intOf(source, "count"));
        assertEquals("2026-12-11", source.get("firstDate"));
        assertEquals("2026-12-14", source.get("lastDate"));
        assertEquals("wechat.csv", source.get("fileName"));

        Resp listResp = call(get("/api/transactions").param("from", "2026-12-01").param("to", "2026-12-31"), token);
        Map<String, Object> txData = map(listResp.body().get("data"));
        assertEquals(5, intOf(txData, "total"));
        assertAmount(txData.get("sum"), "198.90");
        List<Object> records = list(txData.get("records"));
        Map<String, Object> luckin = records.stream().map(this::map)
                .filter(m -> "瑞幸咖啡".equals(m.get("merchant"))).findFirst().orElseThrow();
        assertEquals("08:12", luckin.get("time"));
        assertEquals("咖啡, 大杯", luckin.get("note"));
        assertAmount(luckin.get("amount"), "18.00");
        assertTrue(records.stream().map(this::map).noneMatch(m -> "张三".equals(m.get("merchant"))));

        Resp file = call(get("/api/sources/" + sourceId + "/file"), token);
        assertEquals(200, file.status());
        assertArrayEquals(original, file.bytes());

        // 重复导入
        Resp pv2 = previewFile(token, "wechat.csv", original);
        Map<String, Object> preview2 = pv2.data();
        Object uploadId2 = preview2.get("uploadId");
        Resp v2 = validate(token, uploadId2, mappingOf(preview2), false, true);
        assertEquals(0, intOf(v2.data(), "validCount"));
        assertEquals(5, intOf(v2.data(), "duplicates"));
        assertEquals(1, intOf(v2.data(), "income"));
        Resp c2 = commit(token, uploadId2, mappingOf(preview2), false, true, "重复账单");
        assertEquals(400, c2.status());
        assertEquals("没有可导入的记录", c2.body().get("message"));

        // 关闭去重后可以重复导入
        Resp v3 = validate(token, uploadId2, mappingOf(preview2), false, false);
        assertEquals(5, intOf(v3.data(), "validCount"));
        assertEquals(0, intOf(v3.data(), "duplicates"));

        // 删除数据源级联删除交易和原始文件
        Resp del = call(delete("/api/sources/" + sourceId), token);
        assertEquals(200, del.status());
        assertEquals(5, intOf(del.data(), "deletedTransactions"));
        Resp after = call(get("/api/transactions"), token);
        assertEquals(0, intOf(map(after.body().get("data")), "total"));
        assertEquals(404, call(get("/api/sources/" + sourceId + "/file"), token).status());
    }

    @Test
    void gbkBankStatementWithDebitCreditColumn() throws Exception {
        String token = registerAndLogin("gbkuser");
        Resp pv = previewFile(token, "bank-gbk.csv", resource("bank-gbk.csv"));
        assertEquals(200, pv.status(), pv.raw());
        List<Object> headers = list(pv.data().get("headers"));
        assertEquals("记账日期", map(headers.get(0)).get("label"));
        assertEquals("对方户名", map(headers.get(1)).get("label"));
        assertEquals("借贷标志", map(headers.get(4)).get("label"));

        Map<String, Object> mapping = mappingOf(pv.data());
        assertEquals(0, ((Number) mapping.get("date")).intValue());
        assertEquals(3, ((Number) mapping.get("amount")).intValue());
        assertEquals(1, ((Number) mapping.get("merchant")).intValue());
        assertEquals(4, ((Number) mapping.get("type")).intValue());
        assertNull(mapping.get("category"));

        Resp v = validate(token, pv.data().get("uploadId"), mapping, false, true);
        assertEquals(3, intOf(v.data(), "validCount"));
        assertEquals(1, intOf(v.data(), "income"));
        assertEquals(0, intOf(v.data(), "duplicates"));
        Map<String, Object> first = map(list(v.data().get("samples")).get(0));
        assertEquals("美团商户", first.get("merchant"));
        assertEquals("餐饮", first.get("category"));
        assertAmount(first.get("amount"), "35.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, false, true, "银行流水");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(3, intOf(committed.data(), "imported"));

        Resp listResp = call(get("/api/transactions").param("keyword", "星巴克"), token);
        Map<String, Object> data = map(listResp.body().get("data"));
        assertEquals(1, intOf(data, "total"));
        Map<String, Object> coffee = map(list(data.get("records")).get(0));
        assertEquals("餐饮", coffee.get("category"));
        assertAmount(coffee.get("amount"), "32.00");
    }

    @Test
    void negativeOptionAndPasteSource() throws Exception {
        String token = registerAndLogin("pasteuser");
        String text = "日期,商户,金额\n2026-12-10,美团商户,-35.00\n2026-12-10,滴滴出行,-28.50\n2026-12-09,某某公司,8000.00";
        Resp pv = previewText(token, text, "我的粘贴");
        assertEquals(200, pv.status(), pv.raw());
        assertEquals("我的粘贴", pv.data().get("name"));
        assertEquals("粘贴内容.txt", pv.data().get("fileName"));
        assertEquals(3, intOf(pv.data(), "totalRows"));
        Map<String, Object> mapping = mappingOf(pv.data());

        Resp vFalse = validate(token, pv.data().get("uploadId"), mapping, false, true);
        assertEquals(1, intOf(vFalse.data(), "validCount"));
        assertEquals(2, intOf(vFalse.data(), "income"));

        Resp vTrue = validate(token, pv.data().get("uploadId"), mapping, true, true);
        assertEquals(2, intOf(vTrue.data(), "validCount"));
        assertEquals(1, intOf(vTrue.data(), "income"));
        Map<String, Object> sample = map(list(vTrue.data().get("samples")).get(0));
        assertEquals("美团商户", sample.get("merchant"));
        assertAmount(sample.get("amount"), "35.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, true, true, "粘贴的内容");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(2, intOf(committed.data(), "imported"));
        Resp sources = call(get("/api/sources"), token);
        Map<String, Object> source = map(list(sources.body().get("data")).get(0));
        assertEquals("粘贴的内容", source.get("name"));
        assertEquals("paste", source.get("kind"));
    }

    @Test
    void jsonImportAndCategoryNormalization() throws Exception {
        String token = registerAndLogin("jsonuser");
        Resp pv = previewFile(token, "data.json", resource("data.json"));
        assertEquals(200, pv.status(), pv.raw());
        assertEquals(3, intOf(pv.data(), "totalRows"));
        Map<String, Object> mapping = mappingOf(pv.data());
        assertEquals(0, ((Number) mapping.get("date")).intValue());
        assertEquals(1, ((Number) mapping.get("time")).intValue());
        assertEquals(2, ((Number) mapping.get("merchant")).intValue());
        assertEquals(3, ((Number) mapping.get("amount")).intValue());
        assertEquals(4, ((Number) mapping.get("category")).intValue());
        assertEquals(5, ((Number) mapping.get("note")).intValue());

        Resp v = validate(token, pv.data().get("uploadId"), mapping, false, true);
        assertEquals(3, intOf(v.data(), "validCount"));
        assertEquals(0, intOf(v.data(), "duplicates"));
        List<Object> samples = list(v.data().get("samples"));

        Map<String, Object> first = map(samples.get(0));
        assertEquals("2026-12-14", first.get("date"));
        assertEquals("19:30", first.get("time"));
        assertEquals("测试商户", first.get("merchant"));
        assertEquals("餐饮", first.get("category"));
        assertAmount(first.get("amount"), "88.80");

        Map<String, Object> second = map(samples.get(1));
        assertEquals("2026-12-13", second.get("date"));
        assertEquals("交通", second.get("category"));
        assertAmount(second.get("amount"), "26.50");

        Map<String, Object> third = map(samples.get(2));
        assertEquals("其他", third.get("category"));
        assertAmount(third.get("amount"), "9.90");
    }

    @Test
    void mappingErrorsTemplateAndIsolation() throws Exception {
        String token = registerAndLogin("mapuser");
        Resp pv = previewFile(token, "wechat.csv", resource("wechat.csv"));
        Object uploadId = pv.data().get("uploadId");
        Map<String, Object> mapping = mappingOf(pv.data());
        mapping.put("date", null);
        mapping.put("amount", null);

        Resp v = validate(token, uploadId, mapping, false, true);
        assertEquals(0, intOf(v.data(), "validCount"));
        Map<String, Object> errors = map(v.data().get("errors"));
        assertEquals("请选择日期列", errors.get("date"));
        assertEquals("请选择金额列", errors.get("amount"));
        assertEquals(400, commit(token, uploadId, mapping, false, true, null).status());

        // 上传者隔离：另一个用户不能使用该 uploadId
        String other = registerAndLogin("intruder");
        assertEquals(404, validate(other, uploadId, mappingOf(pv.data()), false, true).status());
        assertEquals(404, commit(other, uploadId, mappingOf(pv.data()), false, true, "偷用").status());

        Resp tpl = call(get("/api/imports/template"), token);
        assertEquals(200, tpl.status());
        assertTrue(tpl.raw().startsWith("\uFEFF日期,时间,商户,分类,金额,备注"), tpl.raw());
        assertEquals((byte) 0xEF, tpl.bytes()[0]);
        assertEquals((byte) 0xBB, tpl.bytes()[1]);
        assertEquals((byte) 0xBF, tpl.bytes()[2]);

        Resp json = call(get("/api/exports/transactions").param("format", "xml"), token);
        assertEquals(400, json.status());
    }

    @Test
    void invalidFilesAreRejectedWithoutLeavingUploads() throws Exception {
        String token = registerAndLogin("baduser");

        Resp unsupported = previewFile(token, "bill.xlsx", "any".getBytes());
        assertEquals(415, unsupported.status(), unsupported.raw());

        Resp badJson = previewFile(token, "bad.json", "{\"a\":".getBytes());
        assertEquals(400, badJson.status(), badJson.raw());

        byte[] headerOnly = "日期,商户,金额\r\n".getBytes();
        Resp noRows = previewFile(token, "header-only.csv", headerOnly);
        assertEquals(400, noRows.status(), noRows.raw());

        Resp empty = previewText(token, "   ", null);
        assertEquals(400, empty.status(), empty.raw());

        byte[] tooLarge = new byte[20 * 1024 * 1024 + 1];
        Resp large = previewFile(token, "big.csv", tooLarge);
        assertEquals(413, large.status(), large.raw());

        Integer uploads = jdbc.queryForObject("select count(*) from import_upload", Integer.class);
        assertEquals(0, uploads);
    }
}
