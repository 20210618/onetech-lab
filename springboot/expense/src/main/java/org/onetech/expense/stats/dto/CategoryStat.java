package org.onetech.expense.stats.dto;

import java.math.BigDecimal;

public record CategoryStat(String name, BigDecimal amount, long count, BigDecimal previous) {
}
