package org.onetech.expense.security;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.onetech.expense.common.BusinessException;

public final class CurrentUser {

    private CurrentUser() {
    }

    public static long id() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "NOT LOGIN");
        }
        return Long.parseLong(jwt.getSubject());
    }
}
