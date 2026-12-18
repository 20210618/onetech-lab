package org.onetech.expense;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

class TransactionApiTest extends AbstractApiTest {

    private static int intOf(Map<String, Object> map, String key) {
        return ((Number) map.get(key)).intValue();
    }

    @Test
    void createUpdateDeleteAndValidation() throws Exception {
        String token = registerAndLogin("bob");
        LocalDate today = LocalDate.now();
        String date = today.minusDays(2).toString();

        Resp created = createTx(token, date, "08:12", "瑞幸咖啡", "餐饮", 18.5);
        assertEquals(201, created.status(), created.raw());
        assertEquals(201, created.body().get("code"));
        Map<String, Object> tx = created.data();
        long id = ((Number) tx.get("id")).longValue();
        assertEquals(date, tx.get("date"));
        assertEquals("08:12", tx.get("time"));
        assertEquals("瑞幸咖啡", tx.get("merchant"));
        assertEquals("餐饮", tx.get("category"));
        assertAmount(tx.get("amount"), "18.50");
        assertEquals("手动记录", tx.get("sourceName"));

        // 再记一笔，仍挂在同一个手动数据源下
        assertEquals(201, createTx(token, today.toString(), null, "地铁乘车", "交通", 4).status());
        Resp sources = call(get("/api/sources"), token);
        List<Object> sourceList = list(sources.body().get("data"));
        assertEquals(1, sourceList.size());
        assertEquals("手动记录", map(sourceList.get(0)).get("name"));
        assertEquals("manual", map(sourceList.get(0)).get("kind"));
        assertEquals(2, intOf(map(sourceList.get(0)), "count"));

        // 校验
        assertEquals(400, createTx(token, date, null, "商户", "餐饮", 0).status());
        assertEquals(400, createTx(token, date, null, "商户", "餐饮", -5).status());
        assertEquals(400, createTx(token, date, null, "", "餐饮", 5).status());
        assertEquals(400, createTx(token, date, null, "商户", "买菜", 5).status());
        assertEquals(400, createTx(token, date, "25:00", "商户", "餐饮", 5).status());
        assertEquals(400, createTx(token, today.plusDays(1).toString(), null, "商户", "餐饮", 5).status());
        assertEquals(400, createTx(token, "2026-13-40", null, "商户", "餐饮", 5).status());

        // 局部更新
        Resp updated = call(put("/api/transactions/" + id).contentType("application/json")
                .content(json(Map.of("category", "购物", "note", "改过的备注"))), token);
        assertEquals(200, updated.status(), updated.raw());
        assertEquals("购物", updated.data().get("category"));
        assertEquals("改过的备注", updated.data().get("note"));
        assertEquals("瑞幸咖啡", updated.data().get("merchant"));

        Resp badCategory = call(put("/api/transactions/" + id).contentType("application/json")
                .content(json(Map.of("category", "不存在"))), token);
        assertEquals(400, badCategory.status());

        // 其他用户不可见、不可改、不可删
        String other = registerAndLogin("carol");
        Resp otherList = call(get("/api/transactions"), other);
        assertEquals(0, intOf(map(otherList.body().get("data")), "total"));
        Resp otherSources = call(get("/api/sources"), other);
        assertEquals(0, list(otherSources.body().get("data")).size());
        assertEquals(404, call(put("/api/transactions/" + id).contentType("application/json")
                .content(json(Map.of("category", "交通"))), other).status());
        assertEquals(404, call(delete("/api/transactions/" + id), other).status());

        // 删除
        assertEquals(200, call(delete("/api/transactions/" + id), token).status());
        assertEquals(404, call(delete("/api/transactions/" + id), token).status());
    }

    @Test
    void listPaginationFilterAndSearch() throws Exception {
        String token = registerAndLogin("dave");
        LocalDate today = LocalDate.now();
        String d1 = today.minusDays(2).toString();
        String d2 = today.minusDays(1).toString();
        String d3 = today.toString();
        assertEquals(201, createTx(token, d1, "08:00", "瑞幸咖啡", "餐饮", 10).status());
        assertEquals(201, createTx(token, d2, "09:00", "地铁乘车", "交通", 20).status());
        assertEquals(201, createTx(token, d3, "10:00", "美团外卖", "餐饮", 30).status());

        Resp page1 = call(get("/api/transactions").param("page", "1").param("size", "2"), token);
        Map<String, Object> data1 = map(page1.body().get("data"));
        assertEquals(2, list(data1.get("records")).size());
        assertEquals(3, intOf(data1, "total"));
        assertEquals(true, data1.get("hasMore"));
        assertAmount(data1.get("sum"), "60.00");
        // 倒序：今天在前
        assertEquals("美团外卖", map(list(data1.get("records")).get(0)).get("merchant"));

        Resp page2 = call(get("/api/transactions").param("page", "2").param("size", "2"), token);
        Map<String, Object> data2 = map(page2.body().get("data"));
        assertEquals(1, list(data2.get("records")).size());
        assertEquals(false, data2.get("hasMore"));

        Resp byCat = call(get("/api/transactions").param("category", "餐饮"), token);
        Map<String, Object> catData = map(byCat.body().get("data"));
        assertEquals(2, intOf(catData, "total"));
        assertAmount(catData.get("sum"), "40.00");
        for (Object row : list(catData.get("records"))) {
            assertEquals("餐饮", map(row).get("category"));
        }

        Resp byKeyword = call(get("/api/transactions").param("keyword", "地铁"), token);
        Map<String, Object> kwData = map(byKeyword.body().get("data"));
        assertEquals(1, intOf(kwData, "total"));
        assertEquals("地铁乘车", map(list(kwData.get("records")).get(0)).get("merchant"));

        Resp all = call(get("/api/transactions").param("category", "all"), token);
        assertEquals(3, intOf(map(all.body().get("data")), "total"));

        Resp byRange = call(get("/api/transactions").param("from", d2).param("to", d2), token);
        assertEquals(1, intOf(map(byRange.body().get("data")), "total"));
    }

    @Test
    void budgetGetAndPut() throws Exception {
        String token = registerAndLogin("erin");
        Resp initial = call(get("/api/budget"), token);
        assertEquals(200, initial.status());
        assertAmount(initial.data().get("monthlyAmount"), "0.00");

        Resp put = call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", 5000))), token);
        assertEquals(200, put.status());
        assertAmount(put.data().get("monthlyAmount"), "5000.00");

        Resp get = call(get("/api/budget"), token);
        assertAmount(get.data().get("monthlyAmount"), "5000.00");

        Resp negative = call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", -1))), token);
        assertEquals(400, negative.status());

        Resp zero = call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", 0))), token);
        assertEquals(200, zero.status());
        assertAmount(zero.data().get("monthlyAmount"), "0.00");
    }
}
