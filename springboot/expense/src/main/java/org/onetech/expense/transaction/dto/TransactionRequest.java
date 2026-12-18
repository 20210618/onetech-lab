package org.onetech.expense.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 新增与局部更新共用：新增时校验必填字段，更新时只处理非 null 字段。
 */
public record TransactionRequest(
        LocalDate date,
        String time,
        String merchant,
        String note,
        String category,
        BigDecimal amount
) {
}
