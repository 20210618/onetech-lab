package org.onetech.expense.stats.service;

import org.onetech.expense.common.BusinessException;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public final class PeriodCalculator {

    private static final String[] WEEKDAYS = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");

    private PeriodCalculator() {
    }

    public record PeriodInfo(
            String period,
            LocalDate anchor,
            LocalDate start,
            LocalDate end,
            boolean isCurrent,
            int days,
            int elapsed,
            LocalDate prevStart,
            LocalDate prevEnd,
            String prevCutoff,
            String prevLabel,
            String title,
            String rangeText,
            String unit
    ) {
    }

    public static PeriodInfo calculate(String period, LocalDate anchor) {
        String p = period == null || period.isBlank() ? "month" : period.trim();
        if (!p.equals("day") && !p.equals("week") && !p.equals("month")) {
            throw new BusinessException("统计周期只能是 day、week 或 month");
        }
        LocalDate today = LocalDate.now();
        LocalDate anchorDate = anchor == null ? today : anchor;
        if (anchorDate.isAfter(today)) {
            anchorDate = today;
        }
        LocalDate start;
        LocalDate end;
        if (p.equals("day")) {
            start = anchorDate;
            end = anchorDate;
        } else if (p.equals("week")) {
            start = anchorDate.minusDays((anchorDate.getDayOfWeek().getValue() + 6) % 7);
            end = start.plusDays(6);
        } else {
            start = anchorDate.withDayOfMonth(1);
            end = anchorDate.with(TemporalAdjusters.lastDayOfMonth());
        }
        boolean isCurrent = !today.isBefore(start) && !today.isAfter(end);
        int days = (int) ChronoUnit.DAYS.between(start, end) + 1;
        int elapsed = isCurrent ? (int) ChronoUnit.DAYS.between(start, today) + 1 : days;

        LocalDate prevStart;
        LocalDate prevEnd;
        String prevLabel;
        if (p.equals("day")) {
            prevStart = start.minusDays(1);
            prevEnd = prevStart;
            prevLabel = isCurrent ? "昨日同期" : "前一日";
        } else if (p.equals("week")) {
            prevStart = start.minusWeeks(1);
            prevEnd = isCurrent ? prevStart.plusDays(elapsed - 1) : prevStart.plusDays(6);
            prevLabel = isCurrent ? "上周同期" : "上周";
        } else {
            prevStart = start.minusMonths(1);
            LocalDate prevMonthEnd = prevStart.with(TemporalAdjusters.lastDayOfMonth());
            prevEnd = isCurrent ? prevStart.withDayOfMonth(Math.min(prevMonthEnd.getDayOfMonth(), elapsed)) : prevMonthEnd;
            prevLabel = isCurrent ? "上月同期" : "上月";
        }
        String cutoff = isCurrent ? LocalTime.now().format(HH_MM) : null;

        String title;
        String rangeText;
        String unit;
        if (p.equals("day")) {
            title = anchorDate.equals(today) ? "今日支出" : (anchorDate.getMonthValue()) + "月" + anchorDate.getDayOfMonth() + "日支出";
            rangeText = anchorDate.getYear() + "年" + anchorDate.getMonthValue() + "月" + anchorDate.getDayOfMonth() + "日 "
                    + weekday(anchorDate);
            unit = "小时";
        } else if (p.equals("week")) {
            String span = weekSpan(start, end);
            title = isCurrent ? "本周支出" : span + "支出";
            rangeText = start.getYear() + "年" + span + (isCurrent ? " · 已过 " + elapsed + " 天" : "");
            unit = "天";
        } else {
            String span = start.getMonthValue() + "月1日–" + end.getDayOfMonth() + "日";
            title = isCurrent ? "本月支出" : start.getYear() + "年" + start.getMonthValue() + "月支出";
            rangeText = start.getYear() + "年" + span + (isCurrent ? " · 已过 " + elapsed + " 天" : "");
            unit = "天";
        }
        return new PeriodInfo(p, anchorDate, start, end, isCurrent, days, elapsed, prevStart, prevEnd, cutoff, prevLabel, title, rangeText, unit);
    }

    private static String weekSpan(LocalDate start, LocalDate end) {
        if (start.getMonth() == end.getMonth()) {
            return start.getMonthValue() + "月" + start.getDayOfMonth() + "日–" + end.getDayOfMonth() + "日";
        }
        return start.getMonthValue() + "月" + start.getDayOfMonth() + "日–"
                + end.getMonthValue() + "月" + end.getDayOfMonth() + "日";
    }

    public static String weekday(LocalDate date) {
        return WEEKDAYS[date.getDayOfWeek().getValue() - 1];
    }
}
