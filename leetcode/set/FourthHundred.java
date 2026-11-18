/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set;

import cn.leetcode.utils.ListNode;
import cn.leetcode.utils.TreeNode;

import java.util.List;

/**
 * FourthHundred
 *
 * @author xinyuxinyuan
 * @since 2023/1/10 0:10
 */
public interface FourthHundred {
    /**
     * 532. 数组中的 k-diff 数对
     *
     * @param nums nums
     * @param k    k
     * @return return the number of unique k-diff pairs in the array.
     */
    int findPairs(int[] nums, int k);

    /**
     * 541. 反转字符串 II
     *
     * @param s 给定一个字符串 s
     * @param k 给定一个整数 k
     * @return 返回反转字符串
     */
    String reverseStr(String s, int k);

    /**
     * 557. 反转字符串中的单词 III
     *
     * @param s 给定一个字符串 s
     * @return 反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序
     */
    String reverseWords(String s);

    /**
     * 605. 种花问题
     *
     * @param flowerbed flowerbed
     * @param n         n
     * @return return if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule.
     */
    boolean canPlaceFlowers(int[] flowerbed, int n);

    /**
     * 658. 找到 K 个最接近的元素
     *
     * @param arr arr
     * @param k   k
     * @param x   x
     * @return return the k the closest integers to x in the array.
     */
    List<Integer> findClosestElements(int[] arr, int k, int x);

    /**
     * 661. 图片平滑器 easy
     *
     * @param img 图片二维数组的表示方式
     * @return 平滑结果
     */
    int[][] imageSmoother(int[][] img);

    /**
     * 680. 验证回文字符串 Ⅱ
     *
     * @param s s
     * @return return true if the s can be palindrome after deleting at most one character from it.
     */
    boolean validPalindrome(String s);

    /**
     * 682. 棒球比赛
     *
     * @param ops The list of operations recorded
     * @return The sum of score
     */
    int calPoints(String[] ops);

    /**
     * 693. 交替位二进制数
     *
     * @param n a positive integer given
     * @return true or false
     */
    boolean hasAlternatingBits(int n);

    /**
     * 696. 计数二进制子串
     *
     * @param s 给定一个字符串 s
     * @return 返回具有相同数量 0 和 1 的非空（连续）子字符串的数量
     */
    int countBinarySubstrings(String s);

    /**
     * 699. 掉落的方块
     *
     * @param positions Given a 2D integer array positions
     * @return Return an integer array answer where ans[i] represents the height described above after dropping the ith
     * square.
     */
    List<Integer> fallingSquares(int[][] positions);

    /**
     * 775. 全局倒置与局部倒置
     *
     * @param nums 给你一个长度为 n 的整数数组 nums
     * @return 当数组 nums 中全局倒置的数量等于局部倒置的数量时，返回 true ；否则，返回 false
     */
    boolean isIdealPermutation(int[] nums);

    /**
     * 790. 多米诺和托米诺平铺
     *
     * @param n 给定整数 n
     * @return 返回可以平铺 2 x n 的面板的方法的数量。对 1000000007 取模
     */
    int numTilings(int n);

    /**
     * 791. 自定义字符串排序
     *
     * @param order 给定两个字符串 order 和 s
     * @param s     给定两个字符串 order 和 s
     * @return 返回满足这个性质的 s 的任意排列
     */
    String customSortString(String order, String s);

    /**
     * 792. 匹配子序列的单词数
     *
     * @param s     给定字符串 s
     * @param words 给定字符串数组 words
     * @return 返回 words[i] 中是s的子序列的单词个数
     */
    int numMatchingSubseq(String s, String[] words);

    /**
     * 719. 找出第 K 小的数对距离
     *
     * @param nums nums
     * @param k    k
     * @return return the kth smallest distance among all the pairs nums[i] and nums[j] where 0 <= i < j < nums.length.
     */
    int smallestDistancePair(int[] nums, int k);

    /**
     * 728. 自除数
     *
     * @param left  start number
     * @param right end number
     * @return All self divisor
     */
    List<Integer> selfDividingNumbers(int left, int right);

    /**
     * 744. 寻找比目标字母大的最小字母
     *
     * @param letters A sorted list of character
     * @param target  a target character
     * @return The smallest character in the array that is larger than target
     */
    char nextGreatestLetter(char[] letters, char target);

    /**
     * 754. 到达终点数字
     *
     * @param target 在一根无限长的数轴上, 你站在 0 的位置, 终点在target的位置
     * @return 返回到达目标所需的最小移动次数
     */
    int reachNumber(int target);

    /**
     * 762. 二进制表示中质数个计算置位
     *
     * @param left  One integer
     * @param right One integer
     * @return return the count of numbers having a prime number of set bits
     */
    int countPrimeSetBits(int left, int right);

    /**
     * 795. 区间子数组个数
     *
     * @param nums  给你一个整数数组 nums
     * @param left  给你一个整数 left
     * @param right 给你一个整数 right
     * @return 找出 nums 中连续、非空且其中最大元素在范围 [left, right] 内的子数组的个数
     */
    int numSubarrayBoundedMax(int[] nums, int left, int right);

    /**
     * 796. 旋转字符串
     *
     * @param s    The String s
     * @param goal The String goal
     * @return if and only if s can become goal after some number of shifts on s.
     */
    boolean rotateString(String s, String goal);

    /**
     * 799. 香槟塔
     *
     * @param poured      倾倒香槟总杯数
     * @param query_row   行数
     * @param query_glass 杯子的位置数
     * @return 返回第 i 行 j 个玻璃杯所盛放的香槟占玻璃杯容积的比例（ i 和 j 都从0开始）。
     */
    double champagneTower(int poured, int query_row, int query_glass);

    /**
     * 804. 唯一摩尔斯密码词
     *
     * @param words Given an array of strings
     * @return The number of different transformations among all words we have
     */
    int uniqueMorseRepresentations(String[] words);

    /**
     * 805. 数组的均值分割
     *
     * @param nums 给定你一个整数数组 nums
     * @return 要将 nums 数组中的每个元素移动到 A 数组 或者 B 数组中，
     * 使得 A 数组和 B 数组不为空，average(A) == average(B) 。
     * 如果可以完成则返回true ，否则返回 false  。
     */
    boolean splitArraySameAverage(int[] nums);

    /**
     * 808. 分汤
     *
     * @param n 有 A 和 B 两种类型 的汤。一开始每种类型的汤有 n 毫升
     * @return 需要返回的值： 汤A 先分配完的概率 +  汤A和汤B 同时分配完的概率 / 2。
     */
    double soupServings(int n);

    /**
     * 809. 情感丰富的文字
     *
     * @param s     给定一个字符串 S
     * @param words 输入一组查询单词
     * @return 输出其中可扩张的单词数量
     */
    int expressiveWords(String s, String[] words);

    /**
     * 812. 最大三角形面积
     *
     * @param points Given an array of points on the X-Y plane points
     * @return return the area of the largest triangle that can be formed by any three different points
     */
    double largestTriangleArea(int[][] points);

    /**
     * 816. 模糊坐标
     *
     * @param s 一个字符串S
     * @return 返回所有可能的原始字符串到一个列表中
     */
    List<String> ambiguousCoordinates(String s);

    /**
     * 856. 括号的分数
     *
     * @param s 给定一个平衡括号字符串 S
     * @return 返回该字符串的分数
     */
    int scoreOfParentheses(String s);

    /**
     * 875. 爱吃香蕉的珂珂
     *
     * @param piles piles
     * @param h     hours
     * @return Return the minimum integer k such that she can eat all the bananas within h hours.
     */
    int minEatingSpeed(int[] piles, int h);

    /**
     * 878. 第 N 个神奇数字
     *
     * @param n 给定三个整数 n , a , b
     * @param a 给定三个整数 n , a , b
     * @param b 给定三个整数 n , a , b
     * @return 返回第 n 个神奇的数字。因为答案可能很大，所以返回答案对 1000000007 取模后的值
     */
    int nthMagicalNumber(int n, int a, int b);

    /**
     * 890. 查找和替换模式
     *
     * @param words   words
     * @param pattern pattern
     * @return return a list of words[i] that match pattern.
     */
    List<String> findAndReplacePattern(String[] words, String pattern);

    /**
     * 891. 子序列宽度之和
     *
     * @param nums 给你一个整数数组 nums
     * @return 返回 nums 的所有非空 子序列 的 宽度之和
     */
    int sumSubseqWidths(int[] nums);

    /**
     * 929. 独特的电子邮件地址
     *
     * @param emails emails
     * @return return the number of different addresses that actually receive mails.
     */
    int numUniqueEmails(String[] emails);

    /**
     * 953. 验证外星语词典
     *
     * @param words Given a sequence of words written in the alien language
     * @param order the order of the alphabet
     * @return return true if and only if the given words are sorted lexicographically in this alien language
     */
    boolean isAlienSorted(String[] words, String order);

    /**
     * 961. 在长度 2N 的数组中找出重复 N 次的元素
     *
     * @param nums nums
     * @return Return the element that is repeated n times.
     */
    int repeatedNTimes(int[] nums);

    /**
     * 965. 单值二叉树
     *
     * @param root Given the root of a binary tree
     * @return return true if the given tree is uni-valued, or false otherwise.
     */
    boolean isUnivalTree(TreeNode root);

    /**
     * 1021. 删除最外层的括号
     *
     * @param s String s
     * @return Return s after removing the outermost parentheses of every primitive string in the primitive decomposition of s.
     */
    String removeOuterParentheses(String s);

    /**
     * 1037. 有效的回旋镖
     *
     * @param points points
     * @return return true if these points are a boomerang.
     */
    boolean isBoomerang(int[][] points);

    /**
     * 1051. 高度检查器
     *
     * @param heights heights
     * @return Return the number of indices where heights[i] != expected[i].
     */
    int heightChecker(int[] heights);

    /**
     * 1106. 解析布尔表达式
     *
     * @param expression 给你一个以字符串形式表述的布尔表达式（boolean） expression
     * @return 返回该式的运算结果
     */
    boolean parseBoolExpr(String expression);

    /**
     * 1138. 字母板上的路径
     *
     * @param target 目标 target
     * @return 返回指令序列，用最小的行动次数让答案和目标 target 相同
     */
    String alphabetBoardPath(String target);

    /**
     * 1233. 删除子文件夹
     *
     * @param folder 一份文件夹列表 folder
     * @return 删除该列表中的所有, 子文件夹返回剩下的文件夹
     */
    List<String> removeSubfolders(String[] folder);

    /**
     * 1234. 替换子串得到平衡字符串
     *
     * @param s 一个字符串 s
     * @return 返回待替换子串的最小可能长度
     */
    int balancedString(String s);

    /**
     * 1250. 检查「好数组」
     *
     * @param nums 一个正整数数组 nums
     * @return 返回 True；否则请返回 False
     */
    boolean isGoodArray(int[] nums);

    /**
     * 1305. 两棵二叉搜索树中的所有元素
     *
     * @param root1 The binary sorted tree
     * @param root2 The binary sorted tree
     * @return A list containing all the integers from both trees sorted in ascending order
     */
    List<Integer> getAllElements(TreeNode root1, TreeNode root2);

    /**
     * 1604. 警告一小时内使用相同员工卡大于等于三次的人
     *
     * @param keyName 给你字符串数组 keyName ,keyName[i] 对应一个人的名字
     * @param keyTime 给你字符串数组 keyTime ,keyTime[i] 对应一个人在某一天内使用员工卡的时间
     * @return 返回去重后的收到系统警告的员工名字，将它们按字典序升序排序后返回
     */
    List<String> alertNames(String[] keyName, String[] keyTime);

    /**
     * 1620. 网络信号最好的坐标
     *
     * @param towers 数组  towers  中包含一些网络信号塔
     * @param radius 整数 radius 表示一个塔 能到达 的 最远距离
     * @return 返回数组 [x, y], 表示信号强度最大的整数坐标点 (x, y). 如果有多个坐标网络信号一样大，请你返回字典序最小的非负坐标
     */
    int[] bestCoordinate(int[][] towers, int radius);

    /**
     * 1662. 检查两个字符串数组是否相等
     *
     * @param word1 给你两个字符串数组 word1
     * @param word2 给你两个字符串数组 word2
     * @return 返回两个数组表示的字符串是否相同
     */
    boolean arrayStringsAreEqual(String[] word1, String[] word2);

    /**
     * 1663. 具有给定数值的最小字符串
     *
     * @param n 一个整数 n
     * @param k 一个整数 k
     * @return 返回长度等于 n 且数值等于 k 的字典序最小的字符串
     */
    String getSmallestString(int n, int k);

    /**
     * 1664. 生成平衡数组的方案数
     *
     * @param nums 一个整数数组 nums
     * @return 返回删除操作后，剩下的数组 nums 是平衡数组的方案数
     */
    int waysToMakeFair(int[] nums);

    /**
     * 1668. 最大重复子字符串
     *
     * @param sequence 给你一个字符串 sequence
     * @param word     如果字符串 word 连续重复 k 次形成的字符串是 sequence 的一个子字符串,那么单词 word 的 重复值为 k
     * @return 返回最大重复值 k
     */
    int maxRepeating(String sequence, String word);

    /**
     * 1669. 合并两个链表
     *
     * @param list1 一个链表 list1，包含的元素 n 个
     * @param a     下标 a
     * @param b     下标 b
     * @param list2 一个链表 list2，包含的元素 m 个
     * @return 返回结果链表的头指针
     */
    ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2);

    /**
     * 1672. 最富有客户的资产总量
     *
     * @param accounts Given an m x n integer grid accounts
     * @return The wealth that the richest customer has
     */
    int maximumWealth(int[][] accounts);

    /**
     * 1678. 设计 Goal 解析器
     *
     * @param command 给你字符串 command
     * @return 返回 Goal 解析器对 command 的解释结果
     */
    String interpret(String command);

    /**
     * 1684. 统计一致字符串的数目
     *
     * @param allowed 一个由不同字符组成的字符串 allowed
     * @param words   一个字符串数组 words
     * @return 返回 words 数组中一致字符串的数目
     */
    int countConsistentStrings(String allowed, String[] words);

    /**
     * 1704. 判断字符串的两半是否相似
     *
     * @param s 给你一个偶数长度的字符串 s。将其拆分成长度相同的两半，前一半为 a ，后一半为 b
     * @return 如果 a 和 b 相似，返回 true ；否则，返回 false
     */
    boolean halvesAreAlike(String s);

    /**
     * 1710. 卡车上的最大单元数
     *
     * @param boxTypes  给你一个二维数组 boxTypes ，
     *                  其中 boxTypes[i] = [numberOfBoxes[i], numberOfUnitsPerBoxi]
     * @param truckSize 整数 truckSize 表示卡车上可以装载 箱子 的 最大数量
     * @return 返回卡车可以装载单元的最大总数
     */
    int maximumUnits(int[][] boxTypes, int truckSize);

    /**
     * 1732. 找到最高海拔
     *
     * @param gain 给你一个长度为 n 的整数数组 gain ，其中 gain[i] 是点 i 和点 i + 1
     *             的净海拔高度差（0 <= i < n）
     * @return 返回最高点的海拔
     */
    int largestAltitude(int[] gain);

    /**
     * 1739. 放置盒子
     *
     * @param n 一个整数 n
     * @return 返回接触地面的盒子的最少可能数量
     */
    int minimumBoxes(int n);

    /**
     * 1742. 盒子中小球的最大数量
     *
     * @param lowLimit  给你一个整数 lowLimit
     * @param highLimit 给你一个整数 highLimit
     * @return 返回放有最多小球的盒子中的小球数量
     */
    int countBalls(int lowLimit, int highLimit);

    /**
     * 1750. 删除字符串两端相同字符后的最短长度
     *
     * @param s 一个只包含字符 'a'，'b' 和 'c' 的字符串 s
     * @return 返回对字符串 s 执行上面操作任意次以后（可能 0 次），能得到的最短长度
     */
    int minimumLength(String s);

    /**
     * 1752. 检查数组是否经排序和轮转得到
     *
     * @param nums 给你一个数组 nums
     * @return 返回 nums 是否能够由源数组轮转若干位置（包括 0 个位置）得到
     */
    boolean check(int[] nums);

    /**
     * 1753. 移除石子的最大得分
     *
     * @param a 三个整数 a 、b 和 c
     * @param b 三个整数 a 、b 和 c
     * @param c 三个整数 a 、b 和 c
     * @return 返回可以得到的最大分数
     */
    int maximumScore(int a, int b, int c);

    /**
     * 1759. 统计同构子字符串的数目
     *
     * @param s 一个字符串 s
     * @return 返回 s 中同构子字符串的数目。由于答案可能很大，只需返回对 1000000007 取余后的结果
     */
    int countHomogenous(String s);

    /**
     * 1760. 袋子里最少数目的球
     *
     * @param nums          一个整数数组 nums
     * @param maxOperations 一个整数 maxOperations
     * @return 返回进行上述操作后的最小开销
     */
    int minimumSize(int[] nums, int maxOperations);

    /**
     * 1763. 最长的美好子字符串
     *
     * @param s 一个字符串 s
     * @return 返回 s 最长的美好子字符串。如果有多个答案，请你返回最早出现的一个。
     * 如果不存在美好子字符串，请你返回一个空字符串
     */
    String longestNiceSubstring(String s);

    /**
     * 1769. 移动所有球到每个盒子所需的最小操作数
     *
     * @param boxes 给你一个长度为 n 的二进制字符串 boxes
     * @return 返回一个长度为 n 的数组
     */
    int[] minOperations(String boxes);

    /**
     * 1773. 统计匹配检索规则的物品数量
     *
     * @param items     items[i] = [type_i, color_i, name_i] ，描述第 i 件物品的类型、颜色以及名称。
     * @param ruleKey   ruleKey 和 ruleValue 表示的检索规则。
     * @param ruleValue ruleKey 和 ruleValue 表示的检索规则。
     * @return 匹配检索规则的物品数量
     */
    int countMatches(List<List<String>> items, String ruleKey, String ruleValue);

    /**
     * 1775. 通过最少操作次数使数组的和相等
     *
     * @param nums1 给你两个长度可能不等的整数数组 nums1 和 nums2
     * @param nums2 给你两个长度可能不等的整数数组 nums1 和 nums2
     * @return 返回使 nums1 中所有数的和与 nums2 中所有数的和相等的最少操作次数
     */
    int minOperations(int[] nums1, int[] nums2);

    /**
     * 1779. 找到最近的有相同 X 或 Y 坐标的点
     *
     * @param x      给你两个整数 x 和 y ，表示一个坐标
     * @param y      给你两个整数 x 和 y ，表示一个坐标
     * @param points 在同一个坐标系下给你一个数组 points
     * @return 请返回距离你当前位置曼哈顿距离最近的有效点的下标(下标从 0 开始)
     */
    int nearestValidPoint(int x, int y, int[][] points);

    /**
     * 1780. 判断一个数字是否可以表示成三的幂的和
     *
     * @param n 给你一个整数 n
     * @return 如果可以将 n 表示成若干个不同的三的幂之和，返回 true ，否则返回 false
     */
    boolean checkPowersOfThree(int n);

    /**
     * 1781. 所有子字符串美丽值之和
     *
     * @param s 一个字符串 s
     * @return 返回它所有子字符串的 美丽值 之和
     */
    int beautySum(String s);

    /**
     * 1785. 构成特定和需要添加的最少元素
     *
     * @param nums  一个整数数组 nums
     * @param limit 两个整数 limit 与 goal
     * @param goal  两个整数 limit 与 goal
     * @return 返回使数组元素总和等于 goal 所需要向数组中添加的最少元素数量
     */
    int minElements(int[] nums, int limit, int goal);

    /**
     * 1798. 你能构造出连续值的最大数目
     *
     * @param coins 一个长度为 n 的整数数组 coins
     * @return 返回从 0 开始(包括 0 ),你最多能构造出多少个连续整数
     */
    int getMaximumConsecutive(int[] coins);
}
