package org.onetech.expense.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.onetech.expense.auth.entity.AppUser;
import org.onetech.expense.auth.mapper.UserMapper;

/**
 * 校验 JWT 中的 ver 与库内 token_version 一致：登出后 token_version 自增，旧令牌立即失效。
 */
@Component
@RequiredArgsConstructor
public class TokenVersionValidator implements OAuth2TokenValidator<Jwt> {

    private static final OAuth2Error INVALID = new OAuth2Error("invalid_token", "token 已失效，请重新登录", null);

    private final UserMapper userMapper;

    @Override
    public OAuth2TokenValidatorResult validate(Jwt token) {
        String subject = token.getSubject();
        Object ver = token.getClaim("ver");
        if (subject == null || !(ver instanceof Number number)) {
            return OAuth2TokenValidatorResult.failure(INVALID);
        }
        AppUser user;
        try {
            user = userMapper.selectById(Long.parseLong(subject));
        } catch (NumberFormatException e) {
            return OAuth2TokenValidatorResult.failure(INVALID);
        }
        if (user == null || user.getTokenVersion() == null || user.getTokenVersion() != number.intValue()) {
            return OAuth2TokenValidatorResult.failure(INVALID);
        }
        return OAuth2TokenValidatorResult.success();
    }
}
