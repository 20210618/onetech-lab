package org.onetech.expense.common;

public final class Texts {

    private Texts() {
    }

    /** 去控制字符、合并空白并截断，对应前端 clean() */
    public static String clean(String raw, int max) {
        if (raw == null) {
            return "";
        }
        String s = raw.replaceAll("[\\u0000-\\u001f\\u007f]+", " ").replaceAll("\\s+", " ").trim();
        String[] chars = s.split("");
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (String ch : chars) {
            if (count >= max) {
                break;
            }
            sb.append(ch);
            count++;
        }
        return sb.toString();
    }

    /** 截断用于错误提示的原文，对应前端 clip() */
    public static String clip(String raw, int max) {
        if (raw == null) {
            return "";
        }
        String s = raw.trim();
        String[] chars = s.split("");
        if (chars.length <= max) {
            return s;
        }
        return String.join("", java.util.Arrays.copyOf(chars, max)) + "…";
    }
}
