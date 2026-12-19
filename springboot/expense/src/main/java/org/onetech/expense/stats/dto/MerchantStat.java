package org.onetech.expense.stats.dto;

import java.math.BigDecimal;

public record MerchantStat(String name, BigDecimal amount, long count, boolean recurring) {
}
