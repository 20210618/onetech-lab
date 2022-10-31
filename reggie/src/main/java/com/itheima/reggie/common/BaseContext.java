package com.itheima.reggie.common;

/**
 * BaseContext
 *
 * @author xinyuxinyuan
 * @since 2022/10/30
 */
public class BaseContext {
    private static final ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    public static void setOperatorId(long id) {
        threadLocal.set(id);
    }

    public static long getOperatorId() {
        return threadLocal.get();
    }
}
