package org.onetech.expense.stats.dto;

import java.math.BigDecimal;
import java.util.List;

public record StatsResponse(
        String period,
        String anchor,
        String start,
        String end,
        boolean isCurrent,
        int days,
        int elapsed,
        String title,
        String rangeText,
        String unit,
        BigDecimal total,
        BigDecimal prevTotal,
        String prevLabel,
        long count,
        BigDecimal avg,
        BigDecimal maxAmount,
        String maxMerchant,
        String maxDate,
        List<Slot> slots,
        long untimed,
        List<CategoryStat> categories,
        List<MerchantStat> merchants,
        BigDecimal fixedTotal,
        long fixedCount,
        List<InsightItem> insights,
        BudgetProgress budget,
        BigDecimal income,
        BigDecimal prevIncome,
        BigDecimal net,
        BigDecimal prevNet,
        long incomeCount,
        BigDecimal incomeAvg,
        List<CategoryStat> incomeCategories,
        long incomeUntimed
) {
}
