package org.onetech.expense;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.AbstractMockHttpServletRequestBuilder;
import org.testcontainers.postgresql.PostgreSQLContainer;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public abstract class AbstractApiTest {

    protected static final JsonMapper JSON = JsonMapper.builder().build();

    private static final PostgreSQLContainer POSTGRES;

    static {
        String url = System.getenv("IT_DB_URL");
        if (url == null || url.isBlank()) {
            POSTGRES = new PostgreSQLContainer("postgres:18-alpine");
            POSTGRES.start();
        } else {
            POSTGRES = null;
        }
    }

    @DynamicPropertySource
    static void datasource(DynamicPropertyRegistry registry) {
        if (POSTGRES != null) {
            registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
            registry.add("spring.datasource.username", POSTGRES::getUsername);
            registry.add("spring.datasource.password", POSTGRES::getPassword);
        } else {
            registry.add("spring.datasource.url", () -> System.getenv("IT_DB_URL"));
            registry.add("spring.datasource.username", () -> System.getenv().getOrDefault("IT_DB_USER", "expense"));
            registry.add("spring.datasource.password", () -> System.getenv().getOrDefault("IT_DB_PASSWORD", "expense"));
        }
    }

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected JdbcTemplate jdbc;

    @BeforeEach
    void cleanDatabase() {
        jdbc.execute("truncate table expense_transaction, expense_source, user_budget, import_upload, app_user restart identity cascade");
    }

    protected String json(Object value) {
        return JSON.writeValueAsString(value);
    }

    protected record Resp(int status, Map<String, Object> body, String raw, byte[] bytes) {
        @SuppressWarnings("unchecked")
        public Map<String, Object> data() {
            return (Map<String, Object>) body.get("data");
        }
    }

    @SuppressWarnings("unchecked")
    protected Resp call(AbstractMockHttpServletRequestBuilder builder, String token) throws Exception {
        if (token != null) {
            builder.header("Authorization", "Bearer " + token);
        }
        MvcResult result = mockMvc.perform(builder).andReturn();
        byte[] bytes = result.getResponse().getContentAsByteArray();
        String raw = new String(bytes, StandardCharsets.UTF_8);
        String contentType = result.getResponse().getContentType();
        Map<String, Object> body = Map.of();
        if (raw.isBlank() || (contentType != null && contentType.contains("json"))) {
            if (!raw.isBlank()) {
                body = JSON.readValue(raw, Map.class);
            }
        }
        return new Resp(result.getResponse().getStatus(), body, raw, bytes);
    }

    protected String registerAndLogin(String username) throws Exception {
        Map<String, Object> register = new LinkedHashMap<>();
        register.put("username", username);
        register.put("password", "secret123");
        register.put("nickname", username + " 的昵称");
        Resp reg = call(post("/api/auth/register").contentType("application/json").content(json(register)), null);
        assertEquals(201, reg.status(), reg.raw());
        Map<String, Object> login = new LinkedHashMap<>();
        login.put("username", username);
        login.put("password", "secret123");
        Resp resp = call(post("/api/auth/login").contentType("application/json").content(json(login)), null);
        assertEquals(200, resp.status(), resp.raw());
        return String.valueOf(resp.data().get("token"));
    }

    protected Resp createTx(String token, String date, String time, String merchant, String category, Object amount) throws Exception {
        return createTx(token, date, time, "expense", merchant, category, amount);
    }

    protected Resp createTx(String token, String date, String time, String type, String merchant, String category, Object amount) throws Exception {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("date", date);
        if (time != null) {
            body.put("time", time);
        }
        body.put("type", type);
        body.put("merchant", merchant);
        body.put("category", category);
        body.put("amount", amount);
        return call(post("/api/transactions").contentType("application/json").content(json(body)), token);
    }

    protected void assertAmount(Object actual, String expected) {
        assertTrue(actual instanceof Number, "expect number but was " + actual);
        BigDecimal value = new BigDecimal(actual.toString()).setScale(2, java.math.RoundingMode.HALF_UP);
        assertEquals(new BigDecimal(expected).setScale(2, java.math.RoundingMode.HALF_UP), value);
    }

    @SuppressWarnings("unchecked")
    protected Map<String, Object> map(Object value) {
        return (Map<String, Object>) value;
    }

    @SuppressWarnings("unchecked")
    protected List<Object> list(Object value) {
        return (List<Object>) value;
    }
}
