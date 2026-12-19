package org.onetech.expense.stats.service;

import org.onetech.expense.transaction.dto.MerchantMonthSum;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 固定支出识别：近 3 个月中至少 2 个月出现、每月恰好 1 笔、金额波动不超过 15%。
 */
public final class RecurringDetector {

    private RecurringDetector() {
    }

    public static Set<String> detect(List<MerchantMonthSum> sums) {
        Map<String, Map<String, MerchantMonthSum>> byMerchant = new HashMap<>();
        for (MerchantMonthSum row : sums) {
            byMerchant.computeIfAbsent(row.getMerchant(), k -> new HashMap<>()).put(row.getMonth(), row);
        }
        Set<String> fixed = new HashSet<>();
        for (Map.Entry<String, Map<String, MerchantMonthSum>> entry : byMerchant.entrySet()) {
            Map<String, MerchantMonthSum> months = entry.getValue();
            if (months.size() < 2) {
                continue;
            }
            boolean singleEach = months.values().stream().allMatch(row -> row.getCount() == 1);
            if (!singleEach) {
                continue;
            }
            BigDecimal max = null;
            BigDecimal min = null;
            for (MerchantMonthSum row : months.values()) {
                if (max == null || row.getAmount().compareTo(max) > 0) {
                    max = row.getAmount();
                }
                if (min == null || row.getAmount().compareTo(min) < 0) {
                    min = row.getAmount();
                }
            }
            if (max != null && min != null && max.signum() > 0
                    && min.divide(max, 6, RoundingMode.HALF_UP).compareTo(new BigDecimal("0.85")) >= 0) {
                fixed.add(entry.getKey());
            }
        }
        return fixed;
    }
}
