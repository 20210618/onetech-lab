package org.onetech.expense;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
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
        assertEquals(6, intOf(v.data(), "validCount"));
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
        assertEquals("expense", map(samples.get(0)).get("type"));
        assertEquals("餐饮", map(samples.get(1)).get("category"));
        assertEquals("交通", map(samples.get(2)).get("category"));
        Map<String, Object> redPacket = map(samples.get(3));
        assertEquals("张三", redPacket.get("merchant"));
        assertEquals("income", redPacket.get("type"));
        assertEquals("其他", redPacket.get("category"));
        assertAmount(redPacket.get("amount"), "200.00");
        assertEquals("购物", map(samples.get(4)).get("category"));

        Resp committed = commit(token, uploadId, mapping, false, true, "微信账单");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(6, intOf(committed.data(), "imported"));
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
        assertEquals(6, intOf(source, "count"));
        assertEquals("2026-12-11", source.get("firstDate"));
        assertEquals("2026-12-14", source.get("lastDate"));
        assertEquals("wechat.csv", source.get("fileName"));

        Resp listResp = call(get("/api/transactions").param("from", "2026-12-01").param("to", "2026-12-31"), token);
        Map<String, Object> txData = map(listResp.body().get("data"));
        assertEquals(6, intOf(txData, "total"));
        assertAmount(txData.get("sum"), "198.90");
        assertAmount(txData.get("incomeSum"), "200.00");
        assertAmount(txData.get("net"), "1.10");
        List<Object> records = list(txData.get("records"));
        Map<String, Object> luckin = records.stream().map(this::map)
                .filter(m -> "瑞幸咖啡".equals(m.get("merchant"))).findFirst().orElseThrow();
        assertEquals("08:12", luckin.get("time"));
        assertEquals("咖啡, 大杯", luckin.get("note"));
        assertAmount(luckin.get("amount"), "18.00");
        Map<String, Object> zhang = records.stream().map(this::map)
                .filter(m -> "张三".equals(m.get("merchant"))).findFirst().orElseThrow();
        assertEquals("income", zhang.get("type"));
        assertEquals("其他", zhang.get("category"));
        assertAmount(zhang.get("amount"), "200.00");

        Resp file = call(get("/api/sources/" + sourceId + "/file"), token);
        assertEquals(200, file.status());
        assertArrayEquals(original, file.bytes());

        // 重复导入
        Resp pv2 = previewFile(token, "wechat.csv", original);
        Map<String, Object> preview2 = pv2.data();
        Object uploadId2 = preview2.get("uploadId");
        Resp v2 = validate(token, uploadId2, mappingOf(preview2), false, true);
        assertEquals(0, intOf(v2.data(), "validCount"));
        assertEquals(6, intOf(v2.data(), "duplicates"));
        assertEquals(0, intOf(v2.data(), "income"));
        Resp c2 = commit(token, uploadId2, mappingOf(preview2), false, true, "重复账单");
        assertEquals(400, c2.status());
        assertEquals("没有可导入的记录", c2.body().get("message"));

        // 关闭去重后可以重复导入
        Resp v3 = validate(token, uploadId2, mappingOf(preview2), false, false);
        assertEquals(6, intOf(v3.data(), "validCount"));
        assertEquals(0, intOf(v3.data(), "duplicates"));
        assertEquals(1, intOf(v3.data(), "income"));

        // 删除数据源级联删除交易和原始文件
        Resp del = call(delete("/api/sources/" + sourceId), token);
        assertEquals(200, del.status());
        assertEquals(6, intOf(del.data(), "deletedTransactions"));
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
        assertEquals(4, intOf(v.data(), "validCount"));
        assertEquals(1, intOf(v.data(), "income"));
        assertEquals(0, intOf(v.data(), "duplicates"));
        Map<String, Object> first = map(list(v.data().get("samples")).get(0));
        assertEquals("美团商户", first.get("merchant"));
        assertEquals("餐饮", first.get("category"));
        assertEquals("expense", first.get("type"));
        assertAmount(first.get("amount"), "35.00");
        Map<String, Object> salary = map(list(v.data().get("samples")).get(2));
        assertEquals("某某公司", salary.get("merchant"));
        assertEquals("income", salary.get("type"));
        assertEquals("工资", salary.get("category"));
        assertAmount(salary.get("amount"), "8000.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, false, true, "银行流水");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(4, intOf(committed.data(), "imported"));
        assertEquals(1, intOf(committed.data(), "income"));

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
        assertEquals(3, intOf(vFalse.data(), "validCount"));
        assertEquals(2, intOf(vFalse.data(), "income"));
        assertEquals("income", map(list(vFalse.data().get("samples")).get(0)).get("type"));

        Resp vTrue = validate(token, pv.data().get("uploadId"), mapping, true, true);
        assertEquals(3, intOf(vTrue.data(), "validCount"));
        assertEquals(1, intOf(vTrue.data(), "income"));
        Map<String, Object> sample = map(list(vTrue.data().get("samples")).get(0));
        assertEquals("美团商户", sample.get("merchant"));
        assertEquals("expense", sample.get("type"));
        assertAmount(sample.get("amount"), "35.00");
        Map<String, Object> salary = map(list(vTrue.data().get("samples")).get(2));
        assertEquals("某某公司", salary.get("merchant"));
        assertEquals("income", salary.get("type"));
        assertAmount(salary.get("amount"), "8000.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, true, true, "粘贴的内容");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(3, intOf(committed.data(), "imported"));
        assertEquals(1, intOf(committed.data(), "income"));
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
    void creditCardBillWithBilingualHeadersAndSettlementAmount() throws Exception {
        String token = registerAndLogin("carduser");
        Resp pv = previewFile(token, "credit-card.csv", resource("credit-card.csv"));
        assertEquals(200, pv.status(), pv.raw());
        assertEquals(4, intOf(pv.data(), "totalRows"));
        List<Object> headers = list(pv.data().get("headers"));
        assertEquals("交易日期", map(headers.get(0)).get("label"));
        assertEquals("入账金额/币种", map(headers.get(5)).get("label"));

        Map<String, Object> mapping = mappingOf(pv.data());
        assertEquals(0, ((Number) mapping.get("date")).intValue());
        assertEquals(3, ((Number) mapping.get("merchant")).intValue());
        assertEquals(5, ((Number) mapping.get("amount")).intValue());
        assertNull(mapping.get("type"));
        assertNull(mapping.get("note"));

        // 入账金额支出为负：负数记支出；正数入账（退款）记为收入
        Resp v = validate(token, pv.data().get("uploadId"), mapping, true, true);
        assertEquals(200, v.status(), v.raw());
        assertEquals(4, intOf(v.data(), "validCount"));
        assertEquals(1, intOf(v.data(), "income"));
        assertEquals(0, list(v.data().get("skips")).size());
        List<Object> samples = list(v.data().get("samples"));
        Map<String, Object> first = map(samples.get(0));
        assertEquals("2026-12-14", first.get("date"));
        assertEquals("财付通-美团", first.get("merchant"));
        assertEquals("餐饮", first.get("category"));
        assertEquals("expense", first.get("type"));
        assertAmount(first.get("amount"), "35.00");
        Map<String, Object> foreign = map(samples.get(1));
        assertEquals("AMAZON.COM", foreign.get("merchant"));
        assertAmount(foreign.get("amount"), "72.50");
        Map<String, Object> refund = map(samples.get(2));
        assertEquals("退款-淘宝", refund.get("merchant"));
        assertEquals("income", refund.get("type"));
        assertEquals("退款", refund.get("category"));
        assertAmount(refund.get("amount"), "20.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, true, true, "招行信用卡");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(4, intOf(committed.data(), "imported"));
        assertEquals(1, intOf(committed.data(), "income"));

        // 支出 35 + 72.50 + 28.50 = 136.00；收入（退款）20.00；结余 -116.00
        Resp stats = call(get("/api/stats").param("period", "month").param("anchor", "2026-12-15"), token);
        Map<String, Object> statsData = map(stats.body().get("data"));
        assertAmount(statsData.get("total"), "136.00");
        assertEquals(3, intOf(statsData, "count"));
        assertAmount(statsData.get("income"), "20.00");
        assertEquals(1, intOf(statsData, "incomeCount"));
        assertAmount(statsData.get("net"), "-116.00");
    }

    @Test
    void creditCardBillWithMultilineBilingualHeader() throws Exception {
        String token = registerAndLogin("cardmulti");
        String text = "\"交易日期\nT Date\",\"入账日期\nP Date\",\"卡号后四位\nCard No.\",\"交易描述\nDescription\","
                + "\"交易金额/币种\nTran Amt/Curr\",\"入账金额/币种\n(支出为-)\nSett Amt/Curr\"\n"
                + "2026-12-14,2026-12-15,8888,财付通-美团,CNY 35.00,-CNY 35.00\n"
                + "2026-12-13,2026-12-14,8888,星巴克,CNY 32.00,-CNY 32.00\n";
        Resp pv = previewText(token, text, "信用卡账单");
        assertEquals(200, pv.status(), pv.raw());
        List<Object> headers = list(pv.data().get("headers"));
        assertEquals("交易日期 T Date", map(headers.get(0)).get("label"));
        assertEquals("入账金额/币种 (支出为-) Sett Amt/Curr", map(headers.get(5)).get("label"));
        Map<String, Object> mapping = mappingOf(pv.data());
        assertEquals(0, ((Number) mapping.get("date")).intValue());
        assertEquals(5, ((Number) mapping.get("amount")).intValue());
        assertEquals(3, ((Number) mapping.get("merchant")).intValue());

        Resp v = validate(token, pv.data().get("uploadId"), mapping, true, true);
        assertEquals(2, intOf(v.data(), "validCount"));
        assertEquals(0, intOf(v.data(), "income"));
        assertAmount(map(list(v.data().get("samples")).get(0)).get("amount"), "35.00");
        assertAmount(map(list(v.data().get("samples")).get(1)).get("amount"), "32.00");
    }

    @Test
    void creditCardStatementKeepsIncomeAndRefundRows() throws Exception {
        String token = registerAndLogin("cardincome");
        String text = "交易日,银行记账日,卡号后四位,交易描述,交易货币/金额,记账货币/金额\n"
                + "Trans Date,Post Date,Card Number,Description,Trx.Amt,Setl.Amt\n"
                + "20261115,20261116,6089,（特约）美团,CNY 15.07,CNY 15.07\n"
                + "20261118,20261118,6089,支付宝－上海拉扎斯信息科技有限公司,CNY -16.80,CNY -16.80\n"
                + "20261203,20261203,6089,银联入账/万建东/6253,CNY -1790.00,CNY -1790.00\n"
                + "20261214,20261214,6089,支付宝－深圳市顶全便利店有限公司,CNY 8.00,CNY 8.00\n";
        Resp pv = previewText(token, text, "信用卡账单");
        assertEquals(200, pv.status(), pv.raw());
        assertEquals(4, intOf(pv.data(), "totalRows"));
        Map<String, Object> mapping = mappingOf(pv.data());

        // 正数为支出、负数为入账（退款/收入）：收入和退款都不过滤，全部可导入
        Resp v = validate(token, pv.data().get("uploadId"), mapping, false, true);
        assertEquals(200, v.status(), v.raw());
        assertEquals(4, intOf(v.data(), "validCount"));
        assertEquals(2, intOf(v.data(), "income"));
        assertEquals(0, intOf(v.data(), "duplicates"));
        assertEquals(0, list(v.data().get("skips")).size());
        List<Object> samples = list(v.data().get("samples"));
        assertEquals(4, samples.size());
        Map<String, Object> expense = map(samples.get(0));
        assertEquals("expense", expense.get("type"));
        // 信用卡账单跨账单周期：统一按交易日入库（交易日 11-15，记账日 11-16）
        assertEquals("2026-11-15", expense.get("date"));
        assertAmount(expense.get("amount"), "15.07");
        Map<String, Object> refund = map(samples.get(1));
        assertEquals("income", refund.get("type"));
        assertAmount(refund.get("amount"), "16.80");
        Map<String, Object> credit = map(samples.get(2));
        assertEquals("income", credit.get("type"));
        assertAmount(credit.get("amount"), "1790.00");

        Resp committed = commit(token, pv.data().get("uploadId"), mapping, false, true, "信用卡账单");
        assertEquals(201, committed.status(), committed.raw());
        assertEquals(4, intOf(committed.data(), "imported"));
        assertEquals(2, intOf(committed.data(), "income"));
        assertEquals(0, intOf(committed.data(), "skipped"));

        Map<String, Object> list = map(call(get("/api/transactions"), token).body().get("data"));
        assertEquals(4, intOf(list, "total"));
        assertAmount(list.get("sum"), "23.07");
        assertAmount(list.get("incomeSum"), "1806.80");
        assertAmount(list.get("net"), "1783.73");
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
        assertTrue(tpl.raw().startsWith("\uFEFF日期,时间,商户,分类,金额,备注,收支类型"), tpl.raw());
        assertEquals((byte) 0xEF, tpl.bytes()[0]);
        assertEquals((byte) 0xBB, tpl.bytes()[1]);
        assertEquals((byte) 0xBF, tpl.bytes()[2]);

        Resp json = call(get("/api/exports/transactions").param("format", "xml"), token);
        assertEquals(400, json.status());
    }

    @Test
    void cancelPreviewDeletesStoredUploadFile() throws Exception {
        String token = registerAndLogin("canceluser");
        Resp pv = previewFile(token, "wechat.csv", resource("wechat.csv"));
        assertEquals(200, pv.status(), pv.raw());
        String uploadId = String.valueOf(pv.data().get("uploadId"));
        String storedPath = jdbc.queryForObject("select stored_path from import_upload where id = ?", String.class, uploadId);
        Path file = Path.of(System.getProperty("java.io.tmpdir"), "expense-test-uploads", storedPath);
        assertTrue(Files.exists(file), "预览阶段临时文件应存在: " + file);

        // 其他用户取消无效，文件与上传记录保留
        String other = registerAndLogin("cancelother");
        assertEquals(200, call(delete("/api/imports/" + uploadId), other).status());
        assertEquals(1, jdbc.queryForObject("select count(*) from import_upload where id = ?", Integer.class, uploadId));
        assertTrue(Files.exists(file));

        // 本人取消：删除落盘文件与上传记录，之后无法继续校验/提交
        assertEquals(200, call(delete("/api/imports/" + uploadId), token).status());
        assertEquals(0, jdbc.queryForObject("select count(*) from import_upload where id = ?", Integer.class, uploadId));
        assertTrue(!Files.exists(file), "取消导入后临时文件应删除: " + file);
        assertEquals(404, validate(token, uploadId, mappingOf(pv.data()), false, true).status());
        assertEquals(404, commit(token, uploadId, mappingOf(pv.data()), false, true, "取消的账单").status());

        // 已提交的上传记录已消费，重复取消为空操作，不影响数据源保留的原始文件
        Resp pv2 = previewFile(token, "wechat.csv", resource("wechat.csv"));
        String uploadId2 = String.valueOf(pv2.data().get("uploadId"));
        Resp committed = commit(token, uploadId2, mappingOf(pv2.data()), false, true, "正常导入");
        assertEquals(201, committed.status(), committed.raw());
        long sourceId = ((Number) committed.data().get("sourceId")).longValue();
        assertEquals(200, call(delete("/api/imports/" + uploadId2), token).status());
        assertEquals(200, call(get("/api/sources/" + sourceId + "/file"), token).status());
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
