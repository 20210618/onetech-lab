package org.onetech.expense;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ExportApiTest extends AbstractApiTest {

    @Test
    void csvExportContainsBomHeaderAndRows() throws Exception {
        String token = registerAndLogin("expuser");
        assertEquals(201, createTx(token, "2025-03-10", "08:00", "早餐店", "餐饮", 18).status());
        assertEquals(201, createTx(token, "2025-03-10", "09:00", "income", "某某公司", "工资", 8000).status());
        assertEquals(201, createTx(token, "2025-03-11", "12:00", "地铁乘车", "交通", 4).status());
        assertEquals(201, createTx(token, "2025-03-12", "19:30", "淘宝", "购物", 129).status());

        MvcResult result = mockMvc.perform(get("/api/exports/transactions").param("format", "csv")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", containsString("attachment")))
                .andExpect(header().string("Content-Disposition", containsString("filename*=UTF-8''")))
                .andReturn();
        String contentType = result.getResponse().getContentType();
        assertNotNull(contentType);
        assertTrue(contentType.startsWith("text/csv"), contentType);
        byte[] bytes = result.getResponse().getContentAsByteArray();
        assertEquals((byte) 0xEF, bytes[0]);
        assertEquals((byte) 0xBB, bytes[1]);
        assertEquals((byte) 0xBF, bytes[2]);

        String csv = result.getResponse().getContentAsString(java.nio.charset.StandardCharsets.UTF_8);
        assertTrue(csv.startsWith("\uFEFF日期,时间,类型,商户,分类,金额,备注,来源"), csv);
        assertTrue(csv.contains("2025-03-10,08:00,支出,早餐店,餐饮,18.00,,手动记录"), csv);
        assertTrue(csv.contains("2025-03-10,09:00,收入,某某公司,工资,8000.00,,手动记录"), csv);
        assertTrue(csv.contains("2025-03-12,19:30,支出,淘宝,购物,129.00,,手动记录"), csv);
        assertTrue(csv.indexOf("2025-03-10") < csv.indexOf("2025-03-12"));

        // from/to 过滤
        String filtered = new String(mockMvc.perform(get("/api/exports/transactions").param("format", "csv")
                        .param("from", "2025-03-11").param("to", "2025-03-31")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsByteArray(),
                java.nio.charset.StandardCharsets.UTF_8);
        assertTrue(!filtered.contains("2025-03-10"), filtered);
        assertTrue(filtered.contains("2025-03-11") && filtered.contains("2025-03-12"), filtered);
    }

    @Test
    @SuppressWarnings("unchecked")
    void jsonExportStructureAndIsolation() throws Exception {
        String token = registerAndLogin("jsonexport");
        assertEquals(201, createTx(token, "2025-03-10", "08:00", "早餐店", "餐饮", 18).status());
        assertEquals(201, createTx(token, "2025-03-11", "12:00", "地铁乘车", "交通", 4).status());
        assertEquals(201, createTx(token, "2025-03-12", "09:00", "income", "某某公司", "工资", 500).status());

        MvcResult result = mockMvc.perform(get("/api/exports/transactions").param("format", "json")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", containsString("attachment")))
                .andReturn();
        String contentType = result.getResponse().getContentType();
        assertTrue(contentType != null && contentType.startsWith("application/json"), contentType);

        Map<String, Object> root = map(JSON.readValue(result.getResponse().getContentAsString(java.nio.charset.StandardCharsets.UTF_8), Map.class));
        assertNotNull(root.get("exportedAt"));
        List<Object> transactions = list(root.get("transactions"));
        assertEquals(3, transactions.size());
        List<Object> sources = list(root.get("sources"));
        assertEquals(1, sources.size());
        Map<String, Object> first = map(transactions.get(0));
        assertEquals("2025-03-10", first.get("date"));
        assertEquals("expense", first.get("type"));
        assertEquals("早餐店", first.get("merchant"));
        assertAmount(first.get("amount"), "18.00");
        assertEquals("手动记录", first.get("sourceName"));
        Map<String, Object> incomeRow = map(transactions.get(2));
        assertEquals("income", incomeRow.get("type"));
        assertEquals("工资", incomeRow.get("category"));
        assertAmount(incomeRow.get("amount"), "500.00");

        Resp other = call(get("/api/exports/transactions").param("format", "json"), registerAndLogin("otheruser"));
        Map<String, Object> otherRoot = map(JSON.readValue(other.raw(), Map.class));
        assertEquals(0, list(otherRoot.get("transactions")).size());
    }
}
