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
        assertEquals("expense", tx.get("type"));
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
    void incomeTransactionsTypeFilteringAndValidation() throws Exception {
        String token = registerAndLogin("frank");
        LocalDate today = LocalDate.now();
        String date = today.toString();

        Resp income = createTx(token, date, "09:00", "income", "某某公司", "工资", 8000);
        assertEquals(201, income.status(), income.raw());
        assertEquals("income", income.data().get("type"));
        assertEquals("工资", income.data().get("category"));
        assertAmount(income.data().get("amount"), "8000.00");
        long incomeId = ((Number) income.data().get("id")).longValue();

        // 分类必须与收支类型匹配
        assertEquals(400, createTx(token, date, null, "expense", "商户", "工资", 10).status());
        assertEquals(400, createTx(token, date, null, "income", "商户", "餐饮", 10).status());
        assertEquals(400, createTx(token, date, null, "transfer", "商户", "工资", 10).status());

        assertEquals(201, createTx(token, date, "12:00", "美团外卖", "餐饮", 30).status());

        Map<String, Object> all = map(call(get("/api/transactions"), token).body().get("data"));
        assertEquals(2, intOf(all, "total"));
        assertAmount(all.get("sum"), "30.00");
        assertAmount(all.get("incomeSum"), "8000.00");
        assertAmount(all.get("net"), "7970.00");

        Map<String, Object> onlyIncome = map(call(get("/api/transactions").param("type", "income"), token).body().get("data"));
        assertEquals(1, intOf(onlyIncome, "total"));
        assertAmount(onlyIncome.get("sum"), "0.00");
        assertAmount(onlyIncome.get("incomeSum"), "8000.00");
        assertAmount(onlyIncome.get("net"), "8000.00");
        assertEquals("income", map(list(onlyIncome.get("records")).get(0)).get("type"));

        Map<String, Object> onlyExpense = map(call(get("/api/transactions").param("type", "expense"), token).body().get("data"));
        assertEquals(1, intOf(onlyExpense, "total"));
        assertAmount(onlyExpense.get("sum"), "30.00");
        assertAmount(onlyExpense.get("incomeSum"), "0.00");
        assertAmount(onlyExpense.get("net"), "-30.00");

        assertEquals(400, call(get("/api/transactions").param("type", "transfer"), token).status());

        // 修改类型时必须同时提供匹配的分类，或分类已匹配
        Resp badUpdate = call(put("/api/transactions/" + incomeId).contentType("application/json")
                .content(json(Map.of("type", "expense"))), token);
        assertEquals(400, badUpdate.status());
        Resp updated = call(put("/api/transactions/" + incomeId).contentType("application/json")
                .content(json(Map.of("type", "expense", "category", "交通"))), token);
        assertEquals(200, updated.status(), updated.raw());
        assertEquals("expense", updated.data().get("type"));
        assertEquals("交通", updated.data().get("category"));
    }

    @Test
    void excludedTransactionsStayRecordedButNotCounted() throws Exception {
        String token = registerAndLogin("excludeuser");
        LocalDate today = LocalDate.now();
        String date = today.toString();
        assertEquals(201, createTx(token, date, "08:00", "早餐店", "餐饮", 30).status());
        Resp meal = createTx(token, date, "12:00", "美团外卖", "餐饮", 50);
        assertEquals(201, meal.status(), meal.raw());
        long mealId = ((Number) meal.data().get("id")).longValue();
        Resp salary = createTx(token, date, "09:00", "income", "某某公司", "工资", 1000);
        assertEquals(201, salary.status(), salary.raw());
        long salaryId = ((Number) salary.data().get("id")).longValue();

        // 手动标记为不计入总数：记录仍保留
        Resp upd = call(put("/api/transactions/" + mealId).contentType("application/json")
                .content(json(Map.of("excluded", true))), token);
        assertEquals(200, upd.status(), upd.raw());
        assertEquals(true, upd.data().get("excluded"));
        Resp updIncome = call(put("/api/transactions/" + salaryId).contentType("application/json")
                .content(json(Map.of("excluded", true))), token);
        assertEquals(200, updIncome.status(), updIncome.raw());

        Map<String, Object> list = map(call(get("/api/transactions"), token).body().get("data"));
        assertEquals(3, intOf(list, "total"));
        assertAmount(list.get("sum"), "30.00");
        assertAmount(list.get("incomeSum"), "0.00");
        assertAmount(list.get("net"), "-30.00");
        Map<String, Object> mealRow = list(list.get("records")).stream().map(this::map)
                .filter(m -> String.valueOf(m.get("id")).equals(String.valueOf(mealId))).findFirst().orElseThrow();
        assertEquals(true, mealRow.get("excluded"));

        // 统计与预算同样不计入 excluded 记录
        Map<String, Object> stats = map(call(get("/api/stats").param("period", "month").param("anchor", date), token)
                .body().get("data"));
        assertAmount(stats.get("total"), "30.00");
        assertAmount(stats.get("income"), "0.00");
        assertAmount(stats.get("net"), "-30.00");
        assertEquals(1, intOf(stats, "count"));
        assertEquals(0, intOf(stats, "incomeCount"));
        Map<String, Object> budget = map(stats.get("budget"));
        assertAmount(budget.get("used"), "30.00");

        // 恢复计入
        Resp restored = call(put("/api/transactions/" + mealId).contentType("application/json")
                .content(json(Map.of("excluded", false))), token);
        assertEquals(200, restored.status(), restored.raw());
        assertEquals(false, restored.data().get("excluded"));
        assertEquals(200, call(put("/api/transactions/" + salaryId).contentType("application/json")
                .content(json(Map.of("excluded", false))), token).status());
        Map<String, Object> listAfter = map(call(get("/api/transactions"), token).body().get("data"));
        assertAmount(listAfter.get("sum"), "80.00");
        assertAmount(listAfter.get("incomeSum"), "1000.00");
        assertAmount(listAfter.get("net"), "920.00");

        // 手动创建时可直接选择不计入总数
        Resp created = call(post("/api/transactions").contentType("application/json")
                .content(json(Map.of("date", date, "merchant", "仅留存", "category", "其他", "amount", 9, "excluded", true))), token);
        assertEquals(201, created.status(), created.raw());
        assertEquals(true, created.data().get("excluded"));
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
