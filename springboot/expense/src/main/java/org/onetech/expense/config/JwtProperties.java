package org.onetech.expense.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.security")
public record JwtProperties(String jwtSecret, Duration jwtTtl) {
}
