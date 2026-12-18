package org.onetech.expense;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class AuthApiTest extends AbstractApiTest {

    private Resp register(String username, String password, String nickname) throws Exception {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("username", username);
        body.put("password", password);
        if (nickname != null) {
            body.put("nickname", nickname);
        }
        return call(post("/api/auth/register").contentType("application/json").content(json(body)), null);
    }

    private Resp login(String username, String password) throws Exception {
        return call(post("/api/auth/login").contentType("application/json")
                .content(json(Map.of("username", username, "password", password))), null);
    }

    @Test
    void registerLoginMeAndLogoutFlow() throws Exception {
        Resp reg = register("alice", "secret123", "  Alice  ");
        assertEquals(201, reg.status(), reg.raw());
        assertEquals(201, reg.body().get("code"));
        assertEquals("alice", reg.data().get("username"));
        assertEquals("Alice", reg.data().get("nickname"));
        assertNotNull(reg.data().get("id"));

        Resp loginResp = login("alice", "secret123");
        assertEquals(200, loginResp.status(), loginResp.raw());
        assertEquals("Bearer", loginResp.data().get("tokenType"));
        String token = String.valueOf(loginResp.data().get("token"));
        assertTrue(token.length() > 20);
        assertEquals("alice", map(loginResp.data().get("user")).get("username"));
        assertNotNull(loginResp.data().get("expiresAt"));

        Resp me = call(get("/api/auth/me"), token);
        assertEquals(200, me.status());
        assertEquals("alice", me.data().get("username"));

        Resp logout = call(post("/api/auth/logout"), token);
        assertEquals(200, logout.status());

        Resp meAfterLogout = call(get("/api/auth/me"), token);
        assertEquals(401, meAfterLogout.status());

        // 重新登录后新 token 有效
        Resp loginAgain = login("alice", "secret123");
        assertEquals(200, loginAgain.status());
        String newToken = String.valueOf(loginAgain.data().get("token"));
        assertEquals(200, call(get("/api/auth/me"), newToken).status());
    }

    @Test
    void registerValidationAndDuplicate() throws Exception {
        assertEquals(201, register("bob", "secret123", null).status());

        Resp duplicate = register("bob", "another123", null);
        assertEquals(409, duplicate.status(), duplicate.raw());
        assertEquals("用户名已被使用", duplicate.body().get("message"));

        assertEquals(400, register("bob2", "123", null).status());
        assertEquals(400, register("ab", "secret123", null).status());
        assertEquals(400, register("bad name", "secret123", null).status());
        assertEquals(400, register("carol", "", null).status());
    }

    @Test
    void loginFailuresAndUnauthorizedAccess() throws Exception {
        assertEquals(201, register("dave", "secret123", null).status());
        assertEquals(401, login("dave", "wrong-pass").status());
        assertEquals(401, login("nobody", "secret123").status());
        assertEquals(400, login("dave", "").status());

        Resp noToken = call(get("/api/transactions"), null);
        assertEquals(401, noToken.status());
        assertEquals("NOT LOGIN", noToken.body().get("message"));

        Resp badToken = call(get("/api/transactions"), "not-a-real-token");
        assertEquals(401, badToken.status());
    }

    @Test
    void healthEndpointIsPublic() throws Exception {
        Resp health = call(get("/actuator/health"), null);
        assertEquals(200, health.status(), health.raw());
        assertEquals("UP", health.body().get("status"));

        // 已登录时访问不存在的路径返回 404，而不是 500
        String token = registerAndLogin("notfound");
        assertEquals(404, call(get("/not-exist.txt"), token).status());
    }
}
