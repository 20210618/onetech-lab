package org.onetech.expense.auth.entity;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class AppUser {
    private Long id;
    private String username;
    private String passwordHash;
    private String nickname;
    private Integer tokenVersion;
    private OffsetDateTime createdAt;
}
