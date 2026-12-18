package org.onetech.expense.auth.dto;

public record AuthResponse(String token, String tokenType, String expiresAt, UserView user) {
}
