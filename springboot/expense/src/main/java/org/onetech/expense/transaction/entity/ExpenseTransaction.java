package org.onetech.expense.transaction.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Data
public class ExpenseTransaction {
    private Long id;
    private Long userId;
    private Long sourceId;
    private LocalDate txDate;
    private String txTime;
    private String txType;
    private String merchant;
    private String note;
    private String category;
    private BigDecimal amount;
    private Boolean excluded;
    private String dedupeKey;
    private OffsetDateTime createdAt;
}
