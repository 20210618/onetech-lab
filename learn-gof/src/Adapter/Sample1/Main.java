/*
 * Copyright (c) 2023 心语心愿
 */

package Adapter.Sample1;

public class Main {
    public static void main(String[] args) {
        Print p = new PrintBanner("Hello");
        p.printWeak();
        p.printStrong();
    }
}
