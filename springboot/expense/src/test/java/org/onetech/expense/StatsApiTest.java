package org.onetech.expense;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

class StatsApiTest extends AbstractApiTest {

    private static int intOf(Map<String, Object> map, String key) {
        return ((Number) map.get(key)).intValue();
    }

    private static double dblOf(Map<String, Object> map, String key) {
        return ((Number) map.get(key)).doubleValue();
    }

    private Resp stats(String token, String period, LocalDate anchor) throws Exception {
        return call(get("/api/stats").param("period", period).param("anchor", anchor.toString()), token);
    }

    private Map<String, Object> data(Resp resp) {
        assertEquals(200, resp.status(), resp.raw());
        return map(resp.body().get("data"));
    }

    @Test
    void dayViewWithHourlySlotsAndUntimed() throws Exception {
        String token = registerAndLogin("dayuser");
        LocalDate today = LocalDate.now();
        assertEquals(201, createTx(token, today.toString(), "00:00", "早餐店", "餐饮", 30).status());
        assertEquals(201, createTx(token, today.toString(), null, "地铁乘车", "交通", 5).status());
        assertEquals(201, createTx(token, today.toString(), "23:59", "夜宵店", "餐饮", 40).status());
        assertEquals(201, createTx(token, today.minusDays(1).toString(), "00:00", "昨日早餐", "餐饮", 15).status());
        assertEquals(201, createTx(token, today.minusDays(1).toString(), "23:59", "昨日夜宵", "餐饮", 60).status());
        assertEquals(201, createTx(token, today.toString(), "09:00", "income", "某某公司", "工资", 100).status());
        assertEquals(201, createTx(token, today.minusDays(1).toString(), "00:00", "income", "某某公司", "工资", 50).status());

        Map<String, Object> d = data(stats(token, "day", today));
        assertEquals("day", d.get("period"));
        assertEquals("今日收支", d.get("title"));
        assertEquals("小时", d.get("unit"));
        assertEquals(true, d.get("isCurrent"));
        assertEquals("昨日同期", d.get("prevLabel"));
        assertAmount(d.get("total"), "75.00");
        assertAmount(d.get("prevTotal"), "15.00");
        assertAmount(d.get("income"), "100.00");
        assertAmount(d.get("prevIncome"), "50.00");
        assertAmount(d.get("net"), "25.00");
        assertAmount(d.get("prevNet"), "35.00");
        assertEquals(3, intOf(d, "count"));
        assertEquals(1, intOf(d, "incomeCount"));
        assertEquals(1, intOf(d, "untimed"));
        assertEquals(0, intOf(d, "incomeUntimed"));
        assertNull(d.get("avg"));
        assertNull(d.get("incomeAvg"));
        assertAmount(d.get("maxAmount"), "40.00");
        assertEquals("夜宵店", d.get("maxMerchant"));

        List<Object> slots = list(d.get("slots"));
        assertEquals(24, slots.size());
        Map<String, Object> slot0 = map(slots.get(0));
        assertEquals("0时", slot0.get("label"));
        assertEquals("0 时", slot0.get("full"));
        assertAmount(slot0.get("current"), "30.00");
        assertAmount(slot0.get("previous"), "15.00");
        assertAmount(slot0.get("incomeCurrent"), "0.00");
        assertAmount(slot0.get("incomePrevious"), "50.00");
        Map<String, Object> slot9 = map(slots.get(9));
        assertAmount(slot9.get("incomeCurrent"), "100.00");
        assertAmount(slot9.get("incomePrevious"), "0.00");
        Map<String, Object> slot23 = map(slots.get(23));
        assertEquals("23 时", slot23.get("full"));
        assertAmount(slot23.get("current"), "40.00");
        assertAmount(slot23.get("previous"), "0.00");

        List<Object> categories = list(d.get("categories"));
        assertEquals(2, categories.size());
        Map<String, Object> top = map(categories.get(0));
        assertEquals("餐饮", top.get("name"));
        assertAmount(top.get("amount"), "70.00");
        assertEquals(2, intOf(top, "count"));
        assertAmount(top.get("previous"), "15.00");

        List<Object> incomeCategories = list(d.get("incomeCategories"));
        assertEquals(1, incomeCategories.size());
        Map<String, Object> salary = map(incomeCategories.get(0));
        assertEquals("工资", salary.get("name"));
        assertAmount(salary.get("amount"), "100.00");
        assertEquals(1, intOf(salary, "count"));
        assertAmount(salary.get("previous"), "50.00");

        String insights = list(d.get("insights")).toString();
        assertTrue(insights.contains("支出集中在 23 时"), insights);
        assertTrue(insights.contains("餐饮是最大的支出项"), insights);
        assertTrue(insights.contains("结余"), insights);
    }

    @Test
    void historicalWeekWithPreviousWeekAlignment() throws Exception {
        String token = registerAndLogin("weekuser");
        assertEquals(201, createTx(token, "2025-03-10", "08:00", "早餐店", "餐饮", 10).status());
        assertEquals(201, createTx(token, "2025-03-12", "12:00", "地铁乘车", "交通", 20).status());
        assertEquals(201, createTx(token, "2025-03-16", "19:00", "淘宝", "购物", 30).status());
        assertEquals(201, createTx(token, "2025-03-04", "08:00", "上周早餐", "餐饮", 5).status());
        assertEquals(201, createTx(token, "2025-03-12", "09:00", "income", "某某公司", "奖金", 200).status());
        assertEquals(200, call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", 500))), token).status());

        Map<String, Object> d = data(stats(token, "week", LocalDate.of(2025, 3, 12)));
        assertEquals("week", d.get("period"));
        assertEquals(false, d.get("isCurrent"));
        assertEquals(7, intOf(d, "days"));
        assertEquals(7, intOf(d, "elapsed"));
        assertEquals("3月10日–16日收支", d.get("title"));
        assertEquals("2025年3月10日–16日", d.get("rangeText"));
        assertEquals("上周", d.get("prevLabel"));
        assertEquals("天", d.get("unit"));
        assertAmount(d.get("total"), "60.00");
        assertAmount(d.get("prevTotal"), "5.00");
        assertAmount(d.get("income"), "200.00");
        assertAmount(d.get("prevIncome"), "0.00");
        assertAmount(d.get("net"), "140.00");
        assertAmount(d.get("prevNet"), "-5.00");
        assertEquals(3, intOf(d, "count"));
        assertEquals(1, intOf(d, "incomeCount"));
        assertAmount(d.get("avg"), "8.57");
        assertAmount(d.get("incomeAvg"), "28.57");

        List<Object> slots = list(d.get("slots"));
        assertEquals(7, slots.size());
        Map<String, Object> monday = map(slots.get(0));
        assertEquals("周一", monday.get("label"));
        assertEquals("3月10日 周一", monday.get("full"));
        assertAmount(monday.get("current"), "10.00");
        assertAmount(monday.get("previous"), "0.00");
        assertAmount(map(slots.get(1)).get("previous"), "5.00");
        assertAmount(map(slots.get(2)).get("current"), "20.00");
        assertAmount(map(slots.get(2)).get("incomeCurrent"), "200.00");
        assertEquals("3月12日 周三", map(slots.get(2)).get("full"));
        assertAmount(map(slots.get(6)).get("current"), "30.00");
        assertEquals("3月16日 周日", map(slots.get(6)).get("full"));

        List<Object> incomeCategories = list(d.get("incomeCategories"));
        assertEquals(1, incomeCategories.size());
        Map<String, Object> bonus = map(incomeCategories.get(0));
        assertEquals("奖金", bonus.get("name"));
        assertAmount(bonus.get("amount"), "200.00");
        assertEquals(1, intOf(bonus, "count"));

        List<Object> categories = list(d.get("categories"));
        assertEquals(3, categories.size());
        assertEquals("购物", map(categories.get(0)).get("name"));
        Map<String, Object> food = categories.stream().map(this::map).filter(m -> "餐饮".equals(m.get("name"))).findFirst().orElseThrow();
        assertAmount(food.get("previous"), "5.00");

        Map<String, Object> budget = map(d.get("budget"));
        assertEquals(true, budget.get("enabled"));
        assertAmount(budget.get("monthlyAmount"), "500.00");
        // 预算按锚点整月统计：3 月共 10 + 20 + 30 + 5 = 65
        assertAmount(budget.get("used"), "65.00");
        assertEquals(0.13, dblOf(budget, "ratio"), 0.0001);
        assertEquals(1.0, dblOf(budget, "timeRatio"), 0.0001);
        assertAmount(budget.get("forecast"), "65.00");
        assertAmount(budget.get("diff"), "-435.00");
        assertEquals(false, budget.get("overBudget"));

        String insights = list(d.get("insights")).toString();
        assertTrue(insights.contains("花钱最多的一天是 3月16日 周日，¥30.00。"), insights);
    }

    @Test
    void historicalMonthWithPreviousMonthComparison() throws Exception {
        String token = registerAndLogin("monthuser");
        assertEquals(201, createTx(token, "2025-03-10", "08:00", "早餐店", "餐饮", 10).status());
        assertEquals(201, createTx(token, "2025-03-12", "12:00", "地铁乘车", "交通", 20).status());
        assertEquals(201, createTx(token, "2025-03-16", "19:00", "淘宝", "购物", 30).status());
        assertEquals(201, createTx(token, "2025-02-10", "08:00", "上月早餐", "餐饮", 5).status());
        assertEquals(201, createTx(token, "2025-03-10", "09:00", "income", "某某公司", "工资", 1000).status());
        assertEquals(201, createTx(token, "2025-02-10", "09:00", "income", "某某公司", "工资", 500).status());

        Map<String, Object> d = data(stats(token, "month", LocalDate.of(2025, 3, 15)));
        assertEquals("month", d.get("period"));
        assertEquals(false, d.get("isCurrent"));
        assertEquals(31, intOf(d, "days"));
        assertEquals(31, intOf(d, "elapsed"));
        assertEquals("2025年3月收支", d.get("title"));
        assertEquals("2025年3月1日–31日", d.get("rangeText"));
        assertEquals("上月", d.get("prevLabel"));
        assertAmount(d.get("total"), "60.00");
        assertAmount(d.get("prevTotal"), "5.00");
        assertAmount(d.get("income"), "1000.00");
        assertAmount(d.get("prevIncome"), "500.00");
        assertAmount(d.get("net"), "940.00");
        assertAmount(d.get("prevNet"), "495.00");
        assertEquals(3, intOf(d, "count"));
        assertEquals(1, intOf(d, "incomeCount"));
        assertAmount(d.get("avg"), "1.94");
        assertAmount(d.get("incomeAvg"), "32.26");
        assertAmount(d.get("maxAmount"), "30.00");
        assertEquals("淘宝", d.get("maxMerchant"));
        assertEquals("2025-03-16", d.get("maxDate"));

        List<Object> slots = list(d.get("slots"));
        assertEquals(31, slots.size());
        assertEquals("10", map(slots.get(9)).get("label"));
        assertEquals("3月10日", map(slots.get(9)).get("full"));
        assertAmount(map(slots.get(9)).get("current"), "10.00");
        assertAmount(map(slots.get(9)).get("previous"), "5.00");
        assertAmount(map(slots.get(9)).get("incomeCurrent"), "1000.00");
        assertAmount(map(slots.get(9)).get("incomePrevious"), "500.00");
        assertAmount(map(slots.get(11)).get("current"), "20.00");
        assertAmount(map(slots.get(15)).get("current"), "30.00");

        List<Object> categories = list(d.get("categories"));
        assertEquals(3, categories.size());
        assertEquals("购物", map(categories.get(0)).get("name"));
        Map<String, Object> food = categories.stream().map(this::map).filter(m -> "餐饮".equals(m.get("name"))).findFirst().orElseThrow();
        assertAmount(food.get("previous"), "5.00");

        List<Object> incomeCategories = list(d.get("incomeCategories"));
        assertEquals(1, incomeCategories.size());
        Map<String, Object> salary = map(incomeCategories.get(0));
        assertEquals("工资", salary.get("name"));
        assertAmount(salary.get("amount"), "1000.00");
        assertAmount(salary.get("previous"), "500.00");

        Map<String, Object> budget = map(d.get("budget"));
        assertEquals(false, budget.get("enabled"));
        assertAmount(budget.get("monthlyAmount"), "0.00");
        assertAmount(budget.get("used"), "60.00");

        String insights = list(d.get("insights")).toString();
        assertTrue(insights.contains("花钱最多的一天是 3月16日，¥30.00。"), insights);
    }

    @Test
    void currentMonthBudgetForecast() throws Exception {
        String token = registerAndLogin("budgetuser");
        LocalDate today = LocalDate.now();
        int dom = today.getDayOfMonth();
        int daysInMonth = today.lengthOfMonth();
        assertEquals(201, createTx(token, today.toString(), "12:00", "今日午餐", "餐饮", 100).status());
        assertEquals(201, createTx(token, today.toString(), "13:00", "地铁乘车", "交通", 20).status());
        LocalDate prevMonthStart = today.withDayOfMonth(1).minusMonths(1);
        assertEquals(201, createTx(token, prevMonthStart.toString(), "00:00", "上月餐饮", "餐饮", 7).status());
        assertEquals(201, createTx(token, today.toString(), "09:00", "income", "某某公司", "工资", 500).status());
        assertEquals(200, call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", 200))), token).status());

        Map<String, Object> d = data(stats(token, "month", today));
        assertEquals("month", d.get("period"));
        assertEquals(true, d.get("isCurrent"));
        assertEquals("本月收支", d.get("title"));
        assertEquals(dom, intOf(d, "elapsed"));
        assertEquals(daysInMonth, intOf(d, "days"));
        assertEquals("上月同期", d.get("prevLabel"));
        assertAmount(d.get("total"), "120.00");
        assertAmount(d.get("prevTotal"), "7.00");
        assertAmount(d.get("income"), "500.00");
        assertEquals(1, intOf(d, "incomeCount"));
        assertAmount(d.get("net"), "380.00");
        assertEquals(2, intOf(d, "count"));
        BigDecimal expectedAvg = BigDecimal.valueOf(120).divide(BigDecimal.valueOf(dom), 2, RoundingMode.HALF_UP);
        assertAmount(d.get("avg"), expectedAvg.toPlainString());

        List<Object> slots = list(d.get("slots"));
        assertEquals(daysInMonth, slots.size());
        Map<String, Object> todaySlot = map(slots.get(dom - 1));
        assertEquals(true, todaySlot.get("today"));
        assertEquals(false, todaySlot.get("future"));
        assertAmount(todaySlot.get("current"), "120.00");
        assertAmount(todaySlot.get("incomeCurrent"), "500.00");
        if (dom < daysInMonth) {
            assertEquals(true, map(slots.get(dom)).get("future"));
            assertFalse((Boolean) map(slots.get(0)).get("future"));
        }

        List<Object> categories = list(d.get("categories"));
        Map<String, Object> food = categories.stream().map(this::map).filter(m -> "餐饮".equals(m.get("name"))).findFirst().orElseThrow();
        assertAmount(food.get("previous"), "7.00");

        Map<String, Object> budget = map(d.get("budget"));
        assertEquals(true, budget.get("enabled"));
        assertAmount(budget.get("monthlyAmount"), "200.00");
        assertAmount(budget.get("used"), "120.00");
        assertEquals(0.6, dblOf(budget, "ratio"), 0.0001);
        assertEquals((double) dom / daysInMonth, dblOf(budget, "timeRatio"), 0.0001);
        BigDecimal expectedForecast = BigDecimal.valueOf(120).multiply(BigDecimal.valueOf(daysInMonth))
                .divide(BigDecimal.valueOf(dom), 2, RoundingMode.HALF_UP);
        assertAmount(budget.get("forecast"), expectedForecast.toPlainString());
        BigDecimal expectedDiff = expectedForecast.subtract(BigDecimal.valueOf(200)).setScale(2, RoundingMode.HALF_UP);
        assertAmount(budget.get("diff"), expectedDiff.toPlainString());
        assertEquals(expectedDiff.signum() > 0, budget.get("overBudget"));
    }

    @Test
    void recurringFixedMerchantsAreDetected() throws Exception {
        String token = registerAndLogin("fixuser");
        assertEquals(201, createTx(token, "2025-03-05", "00:00", "房租", "居住", 1000).status());
        assertEquals(201, createTx(token, "2025-04-05", "00:00", "房租", "居住", 1000).status());
        assertEquals(201, createTx(token, "2025-05-05", "00:00", "房租", "居住", 1000).status());
        assertEquals(201, createTx(token, "2025-04-10", "00:00", "物业费", "居住", 180).status());
        assertEquals(201, createTx(token, "2025-05-10", "00:00", "物业费", "居住", 180).status());
        assertEquals(201, createTx(token, "2025-03-02", "00:00", "超市", "购物", 100).status());
        assertEquals(201, createTx(token, "2025-04-02", "00:00", "超市", "购物", 300).status());
        assertEquals(201, createTx(token, "2025-05-15", "12:00", "午餐", "餐饮", 50).status());

        Map<String, Object> d = data(stats(token, "month", LocalDate.of(2025, 5, 15)));
        assertEquals(3, intOf(d, "count"));
        assertAmount(d.get("total"), "1230.00");
        assertAmount(d.get("income"), "0.00");
        assertAmount(d.get("net"), "-1230.00");
        assertAmount(d.get("fixedTotal"), "1180.00");
        assertEquals(2, intOf(d, "fixedCount"));

        List<Object> merchants = list(d.get("merchants"));
        Map<String, Object> rent = merchants.stream().map(this::map).filter(m -> "房租".equals(m.get("name"))).findFirst().orElseThrow();
        assertEquals(true, rent.get("recurring"));
        Map<String, Object> market = merchants.stream().map(this::map).filter(m -> "超市".equals(m.get("name"))).findFirst().orElse(null);
        if (market != null) {
            assertEquals(false, market.get("recurring"));
        }

        String insights = list(d.get("insights")).toString();
        assertTrue(insights.contains("2 笔固定支出"), insights);
        assertTrue(insights.contains("¥1,180.00"), insights);
    }

    @Test
    void invalidPeriodReturns400() throws Exception {
        String token = registerAndLogin("badperiod");
        Resp resp = call(get("/api/stats").param("period", "year"), token);
        assertEquals(400, resp.status(), resp.raw());
    }
}
