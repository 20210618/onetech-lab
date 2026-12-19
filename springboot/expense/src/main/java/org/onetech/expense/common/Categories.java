package org.onetech.expense.common;

import java.util.List;

public final class Categories {

    public static final String OTHER = "其他";

    public static final List<String> ALL = List.of("餐饮", "交通", "购物", "居住", "娱乐", "医疗", "订阅", OTHER);

    private Categories() {
    }

    public static boolean isValid(String category) {
        return category != null && ALL.contains(category);
    }
}
