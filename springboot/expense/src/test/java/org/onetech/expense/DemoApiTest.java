package org.onetech.expense;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

class DemoApiTest extends AbstractApiTest {

    private static int intOf(Map<String, Object> map, String key) {
        return ((Number) map.get(key)).intValue();
    }

    @Test
    void demoDataIsReproducibleResetOnRepeatAndKeepsUserBudget() throws Exception {
        String token = registerAndLogin("demouser");
        Resp first = call(post("/api/demo-data"), token);
        assertEquals(201, first.status(), first.raw());
        int imported = intOf(first.data(), "imported");
        assertTrue(imported > 200, "示例数据量过少: " + imported);
        assertEquals("示例数据", (call(get("/api/sources"), token)).body() != null ? map(list(call(get("/api/sources"), token).body().get("data")).get(0)).get("name") : null);
        assertAmount(call(get("/api/budget"), token).data().get("monthlyAmount"), "12000.00");
        // 示例数据同时包含收入与支出，可用来看收支与结余统计
        Resp stats = call(get("/api/stats").param("period", "month"), token);
        assertEquals(200, stats.status(), stats.raw());
        assertTrue(((Number) stats.data().get("income")).doubleValue() > 0, "示例数据应包含收入");
        assertTrue(((Number) stats.data().get("total")).doubleValue() > 0, "示例数据应包含支出");

        // 重复调用只保留一份示例数据源，数量一致（固定种子）
        Resp second = call(post("/api/demo-data"), token);
        assertEquals(201, second.status());
        assertEquals(imported, intOf(second.data(), "imported"));
        List<Object> sources = list(call(get("/api/sources"), token).body().get("data"));
        assertEquals(1, sources.size());
        Map<String, Object> source = map(sources.get(0));
        assertEquals("demo", source.get("kind"));
        assertEquals(imported, intOf(source, "count"));

        // 用户自己设置过预算后，再次载入示例数据不覆盖
        assertEquals(200, call(put("/api/budget").contentType("application/json")
                .content(json(Map.of("monthlyAmount", 6000))), token).status());
        assertEquals(201, call(post("/api/demo-data"), token).status());
        assertAmount(call(get("/api/budget"), token).data().get("monthlyAmount"), "6000.00");
    }
}
