/*
 * Copyright (c) 2023 心语心愿
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Solution
 *
 * @author XinYuXinYuan
 * @since 2022/11/24 22:06
 */
public class Solution {


    public static void main(String[] args) throws IOException {
        //TIP 当文本光标位于高亮显示的文本处时按 <shortcut actionId="ShowIntentionActions"/>
        // 查看 IntelliJ IDEA 建议如何修正。

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str;
        //TIP 按 <shortcut actionId="Debug"/> 开始调试代码。我们已经设置了一个 <icon src="AllIcons.Debugger.Db_set_breakpoint"/> 断点
        // 但您始终可以通过按 <shortcut actionId="ToggleLineBreakpoint"/> 添加更多断点。
        while ((str = br.readLine()) != null) {
            System.out.println(str);
        }
    }



}
