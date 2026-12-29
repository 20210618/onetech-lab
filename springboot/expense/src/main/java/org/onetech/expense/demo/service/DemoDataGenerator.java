package org.onetech.expense.demo.service;

import org.springframework.stereotype.Component;
import org.onetech.expense.common.Categories;
import org.onetech.expense.transaction.entity.ExpenseTransaction;
import org.onetech.expense.transaction.service.TransactionService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 示例数据生成器：移植前端 makeDemo()，固定种子 20261215，结果可复现。
 */
@Component
public class DemoDataGenerator {

    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");

    public List<ExpenseTransaction> generate(LocalDate today) {
        Mulberry32 rnd = new Mulberry32(20261215);
        LocalDateTime now = LocalDateTime.now();
        int nowMinutes = now.getHour() * 60 + now.getMinute();
        List<ExpenseTransaction> txs = new ArrayList<>();
        LocalDate start = today.withDayOfMonth(1).minusMonths(5);
        for (LocalDate d = start; !d.isAfter(today); d = d.plusDays(1)) {
            LocalDate date = d;
            DayOfWeek dow = d.getDayOfWeek();
            boolean weekend = dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY;
            int dom = d.getDayOfMonth();
            if (rnd.next() < 0.85) {
                add(txs, date, R(rnd, 420, 540), pick(rnd, "瑞幸咖啡", "全家便利店", "包子铺", "豆浆油条"), "餐饮", price(rnd, 6, 22), "", today, nowMinutes);
            }
            if (rnd.next() < 0.95) {
                add(txs, date, R(rnd, 680, 800), pick(rnd, "美团外卖", "饿了么", "公司食堂", "兰州拉面", "轻食沙拉"), "餐饮", price(rnd, 18, 48), "", today, nowMinutes);
            }
            if (rnd.next() < (weekend ? 0.9 : 0.6)) {
                add(txs, date, R(rnd, 1060, 1240), pick(rnd, "海底捞", "老乡鸡", "日式拉面", "烧烤", "轻食沙拉", "美团外卖"), "餐饮",
                        weekend ? price(rnd, 60, 220) : price(rnd, 25, 95), "", today, nowMinutes);
            }
            if (rnd.next() < 0.18) {
                add(txs, date, R(rnd, 840, 960), pick(rnd, "喜茶", "星巴克", "瑞幸咖啡"), "餐饮", price(rnd, 15, 38), "", today, nowMinutes);
            }
            if (!weekend) {
                add(txs, date, R(rnd, 450, 540), "地铁乘车", "交通", new BigDecimal(pick(rnd, 3, 4, 5)), "", today, nowMinutes);
                add(txs, date, R(rnd, 1080, 1200), "地铁乘车", "交通", new BigDecimal(pick(rnd, 3, 4, 5)), "", today, nowMinutes);
                if (rnd.next() < 0.25) {
                    add(txs, date, R(rnd, 1260, 1380), "滴滴出行", "交通", price(rnd, 18, 46), "", today, nowMinutes);
                }
            } else if (rnd.next() < 0.5) {
                add(txs, date, R(rnd, 600, 1260), pick(rnd, "滴滴出行", "公交乘车", "共享单车"), "交通", price(rnd, 2, 40), "", today, nowMinutes);
            }
            if (rnd.next() < (weekend ? 0.5 : 0.22)) {
                add(txs, date, R(rnd, 600, 1320), pick(rnd, "淘宝", "京东", "拼多多", "盒马鲜生", "山姆会员店", "屈臣氏"), "购物", price(rnd, 29, 420), "", today, nowMinutes);
            }
            if (rnd.next() < (weekend ? 0.5 : 0.12)) {
                add(txs, date, R(rnd, 780, 1260), pick(rnd, "电影票", "Steam 游戏", "健身房", "演出门票", "桌游"), "娱乐", price(rnd, 30, 260), "", today, nowMinutes);
            }
            if (rnd.next() < 0.045) {
                add(txs, date, R(rnd, 540, 1080), pick(rnd, "同仁堂药房", "社区医院", "体检中心"), "医疗", price(rnd, 28, 360), "", today, nowMinutes);
            }
            if (rnd.next() < 0.035) {
                add(txs, date, R(rnd, 600, 1320), pick(rnd, "京东自营", "Apple Store", "戴森官方店", "宜家家居"), "购物", price(rnd, 599, 2499), "", today, nowMinutes);
            }
            if (dom == 5) add(txs, date, 600, "房租", "居住", new BigDecimal("2800"), "", today, nowMinutes);
            if (dom == 10) add(txs, date, 570, "物业费", "居住", new BigDecimal("180"), "", today, nowMinutes);
            if (dom == 15) add(txs, date, 660, "电费", "居住", price(rnd, 118, 262), "", today, nowMinutes);
            if (dom == 18) add(txs, date, 720, "燃气费", "居住", price(rnd, 28, 66), "", today, nowMinutes);
            if (dom == 25) add(txs, date, 620, "手机话费", "居住", new BigDecimal("129"), "", today, nowMinutes);
            if (dom == 8) add(txs, date, 1200, "视频会员", "订阅", new BigDecimal("25"), "", today, nowMinutes);
            if (dom == 12) add(txs, date, 490, "iCloud 存储", "订阅", new BigDecimal("21"), "", today, nowMinutes);
            if (dom == 20) add(txs, date, 1140, "音乐会员", "订阅", new BigDecimal("15"), "", today, nowMinutes);
            if (dom == 22) add(txs, date, 1260, "效率工具订阅", "订阅", new BigDecimal("68"), "", today, nowMinutes);
            // 收入示例：工资、理财收益、偶发红包与兼职，便于查看收支与结余统计
            if (dom == 10) addIncome(txs, date, 600, "某某科技有限公司", "工资", new BigDecimal("18000"), "月薪", today, nowMinutes);
            if (dom == 15) addIncome(txs, date, 720, "余额宝", "理财", price(rnd, 28, 128), "收益", today, nowMinutes);
            if (rnd.next() < 0.08) {
                addIncome(txs, date, R(rnd, 600, 1320), pick(rnd, "微信红包", "亲友转账", "礼金"), "红包", price(rnd, 50, 200), "", today, nowMinutes);
            }
            if (rnd.next() < 0.05) {
                addIncome(txs, date, R(rnd, 1200, 1380), "外包项目结款", "兼职", price(rnd, 300, 1200), "", today, nowMinutes);
            }
        }
        txs.sort(Comparator.comparing(ExpenseTransaction::getTxDate).thenComparing(ExpenseTransaction::getTxTime));
        return txs;
    }

    private static void add(List<ExpenseTransaction> txs, LocalDate date, double minutes, String merchant, String category,
                            BigDecimal amount, String note, LocalDate today, int nowMinutes) {
        add(txs, date, minutes, merchant, category, amount, note, Categories.EXPENSE, today, nowMinutes);
    }

    private static void addIncome(List<ExpenseTransaction> txs, LocalDate date, double minutes, String merchant, String category,
                                  BigDecimal amount, String note, LocalDate today, int nowMinutes) {
        add(txs, date, minutes, merchant, category, amount, note, Categories.INCOME, today, nowMinutes);
    }

    private static void add(List<ExpenseTransaction> txs, LocalDate date, double minutes, String merchant, String category,
                            BigDecimal amount, String note, String txType, LocalDate today, int nowMinutes) {
        int min = (int) Math.floor(minutes);
        if (date.isAfter(today) || (date.equals(today) && min > nowMinutes)) {
            return;
        }
        LocalDateTime dt = date.atStartOfDay().plusMinutes(min);
        String time = dt.format(HH_MM);
        BigDecimal scaled = amount.setScale(2, RoundingMode.HALF_UP);
        ExpenseTransaction tx = new ExpenseTransaction();
        tx.setTxDate(date);
        tx.setTxTime(time);
        tx.setTxType(txType);
        tx.setMerchant(merchant);
        tx.setNote(note);
        tx.setCategory(category);
        tx.setAmount(scaled);
        tx.setExcluded(false);
        tx.setDedupeKey(TransactionService.dedupeKey(txType, date.toString(), time, scaled, merchant));
        txs.add(tx);
    }

    private static double R(Mulberry32 rnd, double a, double b) {
        return a + rnd.next() * (b - a);
    }

    @SafeVarargs
    private static <T> T pick(Mulberry32 rnd, T... items) {
        return items[(int) Math.floor(rnd.next() * items.length)];
    }

    private static BigDecimal price(Mulberry32 rnd, double a, double b) {
        double v = R(rnd, a, b);
        double k = rnd.next();
        if (k < 0.6) {
            return BigDecimal.valueOf(Math.floor(v + 0.5));
        }
        if (k < 0.8) {
            return BigDecimal.valueOf(Math.max(1, Math.floor(v + 0.5) - 0.1));
        }
        return BigDecimal.valueOf(v).setScale(2, RoundingMode.HALF_UP);
    }

    /** 与前端 mulberry32 一致的确定性伪随机数 */
    private static final class Mulberry32 {
        private int a;

        Mulberry32(int seed) {
            this.a = seed;
        }

        double next() {
            a = a + 0x6D2B79F5;
            int t = a;
            t = (t ^ (t >>> 15)) * (t | 1);
            t ^= t + ((t ^ (t >>> 7)) * (t | 61));
            return ((t ^ (t >>> 14)) & 0xFFFFFFFFL) / 4294967296.0;
        }
    }
}
