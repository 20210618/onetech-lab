package org.onetech.expense.common;

import java.util.List;

public final class Categories {

    public static final String OTHER = "其他";
    public static final String EXPENSE = "expense";
    public static final String INCOME = "income";

    public static final List<String> EXPENSE_CATEGORIES = List.of("餐饮", "交通", "购物", "居住", "娱乐", "医疗", "订阅", OTHER);
    public static final List<String> INCOME_CATEGORIES = List.of("工资", "奖金", "兼职", "理财", "红包", "报销", "退款", OTHER);

    private Categories() {
    }

    public static boolean isValidType(String type) {
        return EXPENSE.equals(type) || INCOME.equals(type);
    }

    public static String normalizeType(String type) {
        if (type == null || type.isBlank()) {
            return EXPENSE;
        }
        String normalized = type.trim().toLowerCase();
        if (!isValidType(normalized)) {
            throw new BusinessException("收支类型只能是 expense 或 income");
        }
        return normalized;
    }

    public static List<String> forType(String type) {
        return INCOME.equals(type) ? INCOME_CATEGORIES : EXPENSE_CATEGORIES;
    }

    public static boolean isValid(String type, String category) {
        return category != null && forType(type).contains(category);
    }

    public static boolean isValid(String category) {
        return EXPENSE_CATEGORIES.contains(category);
    }
}
