package org.onetech.expense.common;

import java.math.BigDecimal;
import java.util.List;

public record PageResult<T>(List<T> records, long total, int page, int size, boolean hasMore, BigDecimal sum) {
}
