package org.onetech.expense.stats.service;

import org.onetech.expense.stats.dto.CategoryStat;
import org.onetech.expense.stats.dto.InsightItem;
import org.onetech.expense.stats.dto.Slot;
import org.onetech.expense.transaction.dto.DailyMerchantSum;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * 本期洞察：最多 5 条，返回纯文本 + 强调片段。
 */
public final class InsightBuilder {

    private InsightBuilder() {
    }

    public record Input(
            String period,
            BigDecimal total,
            List<CategoryStat> categories,
            BigDecimal maxAmount,
            String maxMerchant,
            String maxDate,
            List<Slot> slots,
            LocalDate start,
            LocalDate end,
            boolean isCurrent,
            Set<String> recurring,
            List<String> fixedMerchantNames,
            long fixedCount,
            BigDecimal fixedTotal,
            List<DailyMerchantSum> dailyMerchant,
            long smallCount,
            BigDecimal smallAmount
    ) {
    }

    public static List<InsightItem> build(Input in) {
        List<InsightItem> out = new ArrayList<>();
        if (in.total().signum() <= 0) {
            return out;
        }
        BigDecimal total = in.total();

        if (!in.categories().isEmpty()) {
            CategoryStat top = in.categories().getFirst();
            String text = top.name() + "是最大的支出项，" + money(top.amount()) + "，占本期 "
                    + pct(top.amount().divide(total, 6, RoundingMode.HALF_UP)) + "（" + top.count() + " 笔）。";
            out.add(new InsightItem(text, List.of(top.name())));
        }
        if (in.maxMerchant() != null && in.maxAmount() != null && in.maxDate() != null) {
            String money = money(in.maxAmount());
            out.add(new InsightItem("最大的一笔是 " + fmtDay(in.maxDate()) + " 的「" + in.maxMerchant() + "」，" + money + "。",
                    List.of(money)));
        }

        if ("day".equals(in.period())) {
            Slot best = null;
            for (Slot slot : in.slots()) {
                if (slot.current().signum() > 0 && (best == null || slot.current().compareTo(best.current()) > 0)) {
                    best = slot;
                }
            }
            if (best != null && best.current().divide(total, 6, RoundingMode.HALF_UP).compareTo(new BigDecimal("0.3")) >= 0) {
                out.add(new InsightItem("支出集中在 " + best.full() + "，" + money(best.current()) + "，占 "
                        + pct(best.current().divide(total, 6, RoundingMode.HALF_UP)) + "。", List.of(best.full())));
            }
        } else {
            Slot best = null;
            for (Slot slot : in.slots()) {
                if (!slot.future() && slot.current().signum() > 0
                        && (best == null || slot.current().compareTo(best.current()) > 0)) {
                    best = slot;
                }
            }
            if (best != null) {
                out.add(new InsightItem("花钱最多的一天是 " + best.full() + "，" + money(best.current()) + "。",
                        List.of(best.full())));
            }
        }

        if ("month".equals(in.period()) && in.dailyMerchant() != null) {
            weekWeekendInsight(in, out);
        }

        if ("month".equals(in.period()) && in.fixedCount() >= 2) {
            List<String> names = in.fixedMerchantNames();
            String joined = names.stream().limit(2).reduce((a, b) -> a + "、" + b).orElse("固定支出");
            String emphasis = in.fixedCount() + " 笔固定支出";
            out.add(new InsightItem(joined + "等 " + emphasis + "合计 " + money(in.fixedTotal()) + "，占本月 "
                    + pct(in.fixedTotal().divide(total, 6, RoundingMode.HALF_UP)) + "。", List.of(emphasis)));
        }

        if (in.smallCount() >= 3) {
            String emphasis = in.smallCount() + " 笔";
            out.add(new InsightItem("20 元以下的小额支出 " + emphasis + "，合计 " + money(in.smallAmount()) + "。",
                    List.of(emphasis)));
        }

        return out.size() > 5 ? new ArrayList<>(out.subList(0, 5)) : out;
    }

    private static void weekWeekendInsight(Input in, List<InsightItem> out) {
        Map<LocalDate, BigDecimal> byDate = new HashMap<>();
        for (DailyMerchantSum row : in.dailyMerchant()) {
            if (in.recurring().contains(row.getMerchant())) {
                continue;
            }
            byDate.merge(LocalDate.parse(row.getDate()), row.getAmount(), BigDecimal::add);
        }
        LocalDate today = LocalDate.now();
        BigDecimal weekend = BigDecimal.ZERO;
        BigDecimal weekday = BigDecimal.ZERO;
        int weekendDays = 0;
        int weekdayDays = 0;
        for (LocalDate d = in.start(); !d.isAfter(in.end()); d = d.plusDays(1)) {
            if (in.isCurrent() && d.isAfter(today)) {
                break;
            }
            int dow = d.getDayOfWeek().getValue();
            BigDecimal amount = byDate.getOrDefault(d, BigDecimal.ZERO);
            if (dow >= 6) {
                weekend = weekend.add(amount);
                weekendDays++;
            } else {
                weekday = weekday.add(amount);
                weekdayDays++;
            }
        }
        if (weekendDays >= 2 && weekdayDays >= 2 && weekday.signum() > 0) {
            BigDecimal a = weekend.divide(BigDecimal.valueOf(weekendDays), 2, RoundingMode.HALF_UP);
            BigDecimal b = weekday.divide(BigDecimal.valueOf(weekdayDays), 2, RoundingMode.HALF_UP);
            BigDecimal k = a.divide(b, 4, RoundingMode.HALF_UP);
            String avgWeekend = money(a);
            if (k.compareTo(new BigDecimal("1.15")) >= 0) {
                out.add(new InsightItem("不含固定支出，周末日均 " + avgWeekend + "，是工作日的 "
                        + k.setScale(1, RoundingMode.HALF_UP) + " 倍。", List.of(avgWeekend)));
            } else if (k.compareTo(new BigDecimal("0.85")) <= 0) {
                out.add(new InsightItem("不含固定支出，周末日均 " + avgWeekend + "，比工作日低 "
                        + pct(BigDecimal.ONE.subtract(k)) + "。", List.of(avgWeekend)));
            }
        }
    }

    static String money(BigDecimal value) {
        return "¥" + String.format(Locale.ROOT, "%,.2f", value);
    }

    static String pct(BigDecimal ratio) {
        return String.format(Locale.ROOT, "%.1f%%", ratio.doubleValue() * 100);
    }

    private static String fmtDay(String date) {
        LocalDate d = LocalDate.parse(date);
        return d.getMonthValue() + "月" + d.getDayOfMonth() + "日";
    }
}
