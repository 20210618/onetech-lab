package org.onetech.expense.transaction.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 新增与局部更新共用：新增时校验必填字段，更新时只处理非 null 字段。
 * type 取值 expense（支出）/ income（收入），不传默认按支出处理。
 */
public record TransactionRequest(
        LocalDate date,
        String time,
        String merchant,
        String note,
        String category,
        BigDecimal amount,
        String type,
        Boolean excluded
) {
}
