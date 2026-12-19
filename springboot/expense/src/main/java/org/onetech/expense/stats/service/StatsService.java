package org.onetech.expense.stats.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.onetech.expense.budget.mapper.BudgetMapper;
import org.onetech.expense.stats.dto.BudgetProgress;
import org.onetech.expense.stats.dto.CategoryStat;
import org.onetech.expense.stats.dto.InsightItem;
import org.onetech.expense.stats.dto.MerchantStat;
import org.onetech.expense.stats.dto.Slot;
import org.onetech.expense.stats.dto.StatsResponse;
import org.onetech.expense.stats.service.PeriodCalculator.PeriodInfo;
import org.onetech.expense.transaction.dto.CategorySum;
import org.onetech.expense.transaction.dto.DailyMerchantSum;
import org.onetech.expense.transaction.dto.DailySum;
import org.onetech.expense.transaction.dto.MerchantMonthSum;
import org.onetech.expense.transaction.dto.MerchantSum;
import org.onetech.expense.transaction.dto.SmallSum;
import org.onetech.expense.transaction.dto.TimeSum;
import org.onetech.expense.transaction.entity.ExpenseTransaction;
import org.onetech.expense.transaction.mapper.TransactionMapper;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StatsService {

    private static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    private final TransactionMapper transactionMapper;
    private final BudgetMapper budgetMapper;

    public StatsResponse stats(long userId, String period, LocalDate anchor) {
        PeriodInfo info = PeriodCalculator.calculate(period, anchor);
        LocalDate today = LocalDate.now();

        List<CategorySum> curCatsRaw = transactionMapper.sumByCategory(userId, info.start(), info.end(), null);
        List<CategorySum> prevCatsRaw = transactionMapper.sumByCategory(userId, info.prevStart(), info.prevEnd(), info.prevCutoff());
        BigDecimal total = sumAmounts(curCatsRaw);
        long count = sumCounts(curCatsRaw);
        BigDecimal prevTotal = sumAmounts(prevCatsRaw);

        Map<String, BigDecimal> prevCatMap = new HashMap<>();
        for (CategorySum row : prevCatsRaw) {
            prevCatMap.merge(row.getCategory(), row.getAmount(), BigDecimal::add);
        }
        List<CategoryStat> categories = curCatsRaw.stream()
                .sorted(Comparator.comparing(CategorySum::getAmount).reversed())
                .map(row -> new CategoryStat(row.getCategory(), scale2(row.getAmount()), row.getCount(),
                        scale2(prevCatMap.getOrDefault(row.getCategory(), ZERO))))
                .toList();

        List<Slot> slots = new ArrayList<>();
        long untimed = 0;
        if ("day".equals(info.period())) {
            Map<Integer, BigDecimal> curHour = new HashMap<>();
            Map<Integer, BigDecimal> prevHour = new HashMap<>();
            for (TimeSum row : transactionMapper.sumByTime(userId, info.start(), null)) {
                if (row.getTime() == null || row.getTime().isEmpty()) {
                    untimed += row.getCount();
                    continue;
                }
                curHour.merge(Integer.parseInt(row.getTime().substring(0, 2)), row.getAmount(), BigDecimal::add);
            }
            for (TimeSum row : transactionMapper.sumByTime(userId, info.prevStart(), info.prevCutoff())) {
                if (row.getTime() == null || row.getTime().isEmpty()) {
                    continue;
                }
                prevHour.merge(Integer.parseInt(row.getTime().substring(0, 2)), row.getAmount(), BigDecimal::add);
            }
            for (int h = 0; h < 24; h++) {
                slots.add(new Slot(h % 3 == 0 ? h + "时" : "", h + " 时",
                        scale2(curHour.getOrDefault(h, ZERO)), scale2(prevHour.getOrDefault(h, ZERO)), false, false));
            }
        } else {
            boolean week = "week".equals(info.period());
            Map<String, BigDecimal> curDaily = new HashMap<>();
            for (DailySum row : transactionMapper.sumByDateRange(userId, info.start(), info.end(), null)) {
                curDaily.put(row.getDate(), row.getAmount());
            }
            Map<LocalDate, BigDecimal> prevDaily = new HashMap<>();
            for (DailySum row : transactionMapper.sumByDateRange(userId, info.prevStart(), info.prevEnd(), info.prevCutoff())) {
                prevDaily.put(LocalDate.parse(row.getDate()), row.getAmount());
            }
            for (int i = 0; i < info.days(); i++) {
                LocalDate d = info.start().plusDays(i);
                String full;
                String label;
                if (week) {
                    String weekday = PeriodCalculator.weekday(d);
                    full = d.getMonthValue() + "月" + d.getDayOfMonth() + "日 " + weekday;
                    label = weekday;
                } else {
                    full = d.getMonthValue() + "月" + d.getDayOfMonth() + "日";
                    label = String.valueOf(d.getDayOfMonth());
                }
                slots.add(new Slot(label, full, scale2(curDaily.getOrDefault(d.toString(), ZERO)), ZERO,
                        d.isAfter(today), d.equals(today)));
            }
            for (Map.Entry<LocalDate, BigDecimal> entry : prevDaily.entrySet()) {
                int idx = week ? (int) ChronoUnit.DAYS.between(info.prevStart(), entry.getKey())
                        : entry.getKey().getDayOfMonth() - 1;
                if (idx >= 0 && idx < slots.size()) {
                    Slot old = slots.get(idx);
                    slots.set(idx, new Slot(old.label(), old.full(), old.current(), scale2(entry.getValue()),
                            old.future(), old.today()));
                }
            }
        }

        ExpenseTransaction maxTx = transactionMapper.selectMax(userId, info.start(), info.end());
        BigDecimal maxAmount = maxTx == null ? null : scale2(maxTx.getAmount());
        String maxMerchant = maxTx == null ? null : maxTx.getMerchant();
        String maxDate = maxTx == null ? null : maxTx.getTxDate().toString();

        YearMonth anchorMonth = YearMonth.from(info.anchor());
        LocalDate recFrom = anchorMonth.minusMonths(2).atDay(1);
        LocalDate recTo = anchorMonth.atEndOfMonth();
        List<MerchantMonthSum> recSums = transactionMapper.sumByMerchantMonth(userId, recFrom, recTo);
        Set<String> recurring = RecurringDetector.detect(recSums);

        List<MerchantSum> merchantSums = transactionMapper.sumByMerchant(userId, info.start(), info.end());
        List<MerchantStat> merchants = merchantSums.stream().limit(5)
                .map(row -> new MerchantStat(row.getMerchant(), scale2(row.getAmount()), row.getCount(),
                        recurring.contains(row.getMerchant())))
                .toList();
        BigDecimal fixedTotal = BigDecimal.ZERO;
        long fixedCount = 0;
        List<String> fixedNames = new ArrayList<>();
        for (MerchantSum row : merchantSums) {
            if (recurring.contains(row.getMerchant())) {
                fixedTotal = fixedTotal.add(row.getAmount());
                fixedCount += row.getCount();
                fixedNames.add(row.getMerchant());
            }
        }
        fixedTotal = scale2(fixedTotal);

        SmallSum small = transactionMapper.smallSum(userId, info.start(), info.end());
        long smallCount = small == null ? 0 : small.getCount();
        BigDecimal smallAmount = small == null || small.getAmount() == null ? ZERO : scale2(small.getAmount());

        List<DailyMerchantSum> dailyMerchant = "month".equals(info.period())
                ? transactionMapper.sumByDateMerchant(userId, info.start(), info.end())
                : List.of();

        List<InsightItem> insights = InsightBuilder.build(new InsightBuilder.Input(
                info.period(), total, categories, maxAmount, maxMerchant, maxDate, slots,
                info.start(), info.end(), info.isCurrent(), recurring, fixedNames, fixedCount, fixedTotal,
                dailyMerchant, smallCount, smallAmount));

        BigDecimal avg = "day".equals(info.period()) || info.elapsed() <= 0
                ? null
                : total.divide(BigDecimal.valueOf(info.elapsed()), 2, RoundingMode.HALF_UP);

        BudgetProgress budget = buildBudget(userId, info.anchor());

        return new StatsResponse(
                info.period(), info.anchor().toString(), info.start().toString(), info.end().toString(),
                info.isCurrent(), info.days(), info.elapsed(), info.title(), info.rangeText(), info.unit(),
                total, prevTotal, info.prevLabel(), count, avg, maxAmount, maxMerchant, maxDate,
                slots, untimed, categories, merchants, fixedTotal, fixedCount, insights, budget);
    }

    private BudgetProgress buildBudget(long userId, LocalDate anchor) {
        LocalDate today = LocalDate.now();
        LocalDate monthStart = anchor.withDayOfMonth(1);
        LocalDate monthEnd = anchor.with(TemporalAdjusters.lastDayOfMonth());
        boolean monthCurrent = !today.isBefore(monthStart) && !today.isAfter(monthEnd);
        int monthDays = monthEnd.getDayOfMonth();
        int monthElapsed = monthCurrent ? today.getDayOfMonth() : monthDays;

        BigDecimal monthlyAmount = budgetMapper.selectMonthlyAmount(userId);
        if (monthlyAmount == null) {
            monthlyAmount = BigDecimal.ZERO;
        }
        monthlyAmount = scale2(monthlyAmount);
        BigDecimal used = transactionMapper.sumPage(userId, monthStart, monthEnd, null, null);
        used = scale2(used == null ? BigDecimal.ZERO : used);
        boolean enabled = monthlyAmount.signum() > 0;
        BigDecimal ratio = enabled
                ? used.divide(monthlyAmount, 4, RoundingMode.HALF_UP)
                : BigDecimal.ZERO.setScale(4, RoundingMode.HALF_UP);
        BigDecimal timeRatio = BigDecimal.valueOf(monthElapsed)
                .divide(BigDecimal.valueOf(monthDays), 4, RoundingMode.HALF_UP);
        BigDecimal forecast;
        if (monthCurrent && monthElapsed > 0) {
            forecast = used.multiply(BigDecimal.valueOf(monthDays))
                    .divide(BigDecimal.valueOf(monthElapsed), 2, RoundingMode.HALF_UP);
        } else {
            forecast = used;
        }
        forecast = scale2(forecast);
        BigDecimal diff = scale2(forecast.subtract(monthlyAmount));
        boolean overBudget = enabled && diff.signum() > 0;
        return new BudgetProgress(enabled, monthlyAmount, used, ratio, timeRatio, forecast, diff, overBudget);
    }

    private static BigDecimal scale2(BigDecimal value) {
        if (value == null) {
            return ZERO;
        }
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private static BigDecimal sumAmounts(List<CategorySum> rows) {
        BigDecimal total = BigDecimal.ZERO;
        for (CategorySum row : rows) {
            total = total.add(row.getAmount());
        }
        return scale2(total);
    }

    private static long sumCounts(List<CategorySum> rows) {
        long count = 0;
        for (CategorySum row : rows) {
            count += row.getCount();
        }
        return count;
    }
}
