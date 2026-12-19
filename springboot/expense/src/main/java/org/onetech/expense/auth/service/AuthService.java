package org.onetech.expense.auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.onetech.expense.auth.dto.AuthResponse;
import org.onetech.expense.auth.dto.LoginRequest;
import org.onetech.expense.auth.dto.RegisterRequest;
import org.onetech.expense.auth.dto.UserView;
import org.onetech.expense.auth.entity.AppUser;
import org.onetech.expense.auth.mapper.UserMapper;
import org.onetech.expense.common.BusinessException;
import org.onetech.expense.config.JwtProperties;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final JwtProperties jwtProperties;

    @Transactional
    public UserView register(RegisterRequest request) {
        if (userMapper.selectByUsername(request.username()) != null) {
            throw new BusinessException(HttpStatus.CONFLICT, "用户名已被使用");
        }
        AppUser user = new AppUser();
        user.setUsername(request.username());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setNickname(request.nickname() == null ? "" : request.nickname().trim());
        user.setTokenVersion(0);
        try {
            userMapper.insert(user);
        } catch (DuplicateKeyException e) {
            throw new BusinessException(HttpStatus.CONFLICT, "用户名已被使用");
        }
        return toView(user);
    }

    public AuthResponse login(LoginRequest request) {
        AppUser user = userMapper.selectByUsername(request.username());
        if (user == null || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "用户名或密码错误");
        }
        Instant now = Instant.now();
        Instant expiresAt = now.plus(jwtProperties.jwtTtl());
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(String.valueOf(user.getId()))
                .claim("username", user.getUsername())
                .claim("ver", user.getTokenVersion())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new AuthResponse(token, "Bearer", expiresAt.toString(), toView(user));
    }

    @Transactional
    public void logout(long userId) {
        userMapper.bumpTokenVersion(userId);
    }

    public UserView me(long userId) {
        AppUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "NOT LOGIN");
        }
        return toView(user);
    }

    private UserView toView(AppUser user) {
        return new UserView(user.getId(), user.getUsername(), user.getNickname());
    }
}
