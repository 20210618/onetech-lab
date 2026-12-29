package org.onetech.expense.common;

import java.math.BigDecimal;
import java.util.List;

/**
 * 交易分页结果：sum 为筛选集合中的支出合计，incomeSum 为收入合计，net 为结余（收入 - 支出）。
 */
public record PageResult<T>(List<T> records, long total, int page, int size, boolean hasMore,
                            BigDecimal sum, BigDecimal incomeSum, BigDecimal net) {
}
