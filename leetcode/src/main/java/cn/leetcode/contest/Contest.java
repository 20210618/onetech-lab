/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.contest;


import cn.leetcode.utils.TreeNode;

import java.util.List;

/**
 * contest.Contest
 *
 * @author xinyuxinyuan
 * @since 2022/11/6 11:25
 */
public interface Contest {
    /**
     * 2461. 长度为 K 子数组中的最大和
     *
     * @param nums 给你一个整数数组 nums
     * @param k    给你一个整数 k
     * @return 返回满足题面要求的最大子数组和。如果不存在子数组满足这些条件，返回 0
     */
    long maximumSubarraySum(int[] nums, int k);

    /**
     * 6229. 对数组执行操作
     *
     * @param nums 一个下标从 0 开始的数组 nums，数组大小为 n，且由非负整数组成
     * @return 返回结果数组
     */
    int[] applyOperations(int[] nums);

    /**
     * 6233. 温度转换 显示英文描述
     *
     * @param celsius 给你一个四舍五入到两位小数的非负浮点数 celsius 来表示温度
     * @return 你需要将摄氏度转换为 开氏度（Kelvin）和 华氏度（Fahrenheit），
     * 并以数组 ans = [kelvin, fahrenheit] 的形式返回结果。
     */
    double[] convertTemperature(double celsius);

    /**
     * 6237. 不同的平均值数目
     *
     * @param nums 给你一个下标从 0 开始长度为 偶数 的整数数组 nums
     * @return 返回能得到的不同平均值的数目
     */
    int distinctAverages(int[] nums);

    /**
     * 6241. 数组中不等三元组的数目
     *
     * @param nums 给你一个下标从 0 开始的正整数数组 nums
     * @return 返回满足条件三元组的数目
     */
    int unequalTriplets(int[] nums);

    /**
     * 6242. 二叉搜索树最近节点查询
     *
     * @param root    给你一个二叉搜索树的根节点 root
     * @param queries 给你一个由正整数组成、长度为 n 的数组 queries
     * @return 返回一个长度为 n 的 二维 答案数组 answer ，其中 answer[i] = [mini, maxi]
     */
    List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries);

    /**
     * 6245. 找出中枢整数
     *
     * @param n 给你一个正整数 n
     * @return 返回满足下述条件的中枢整数 x
     */
    int pivotInteger(int n);

    /**
     * 6246. 追加字符以获得子序列
     *
     * @param s 给你两个仅由小写英文字母组成的字符串 s 和 t
     * @param t 给你两个仅由小写英文字母组成的字符串 s 和 t
     * @return 返回需要追加的最少字符数
     */
    int appendCharacters(String s, String t);

    /**
     * 6249. 分割圆的最少切割次数
     *
     * @param n 给你一个整数 n
     * @return 请你返回将圆切割成相等的 n 等分的最少切割次数
     */
    int numberOfCuts(int n);

    /**
     * 6250. 行和列中一和零的差值
     *
     * @param grid 给你一个下标从 0 开始的 m x n 二进制矩阵 grid
     * @return 请你返回差值矩阵 diff
     */
    int[][] onesMinusZeros(int[][] grid);

    /**
     * 6253. 回环句
     *
     * @param sentence 给你一个字符串 sentence
     * @return 判断它是不是一个回环句。如果是，返回 true ；否则，返回 false
     */
    boolean isCircularSentence(String sentence);

    /**
     * 6254. 划分技能点相等的团队
     *
     * @param skill 给你一个正整数数组 skill ，数组长度为偶数 n
     * @return 返回所有团队的化学反应之和，如果无法使每个团队的技能点之和相等，则返回 -1
     */
    long dividePlayers(int[] skill);

    /**
     * 6257. 删除每行中的最大值
     *
     * @param grid 一个 m x n 大小的矩阵 grid
     * @return 从每一行删除值最大的元素, 将删除元素中的最大值与答案相加. 返回执行上述操作后的答案
     */
    int deleteGreatestValue(int[][] grid);

    /**
     * 6258. 数组中最长的方波
     *
     * @param nums 一个整数数组 nums
     * @return 返回 nums 中 最长方波 的长度
     */
    int longestSquareStreak(int[] nums);

    /**
     * 6261. 数组中字符串的最大值
     *
     * @param strs 一个字符串数组 strs
     * @return 返回 strs 中字符串的 最大值
     */
    int maximumValue(String[] strs);

    /**
     * 6269. 到目标字符串的最短距离
     *
     * @param words      给一个下标从 0 开始的环形字符串数组 words
     * @param target     一个字符串 target
     * @param startIndex 从 startIndex 开始，你一次可以用 1 步移动到下一个或者前一个单词
     * @return 返回到达目标字符串 target 所需的最短距离。如果 words 中不存在字符串 target ，返回 -1
     */
    int closetTarget(String[] words, String target, int startIndex);

    /**
     * 6273. 最多可以摧毁的敌人城堡数目
     *
     * @param forts 一个长度为 n，下标从 0 开始的整数数组 forts
     * @return 返回最多可以摧毁的敌人城堡数目
     */
    int captureForts(int[] forts);

    /**
     * 6281. 正整数和负整数的最大计数
     *
     * @param nums 一个按非递减顺序排列的数组 nums
     * @return 返回正整数数目和负整数数目中的最大值
     */
    int maximumCount(int[] nums);

    /**
     * 6282. 执行 K 次操作后的最大分数
     *
     * @param nums 一个下标从 0 开始的整数数组 nums
     * @param k    一个整数 k
     * @return 返回在恰好执行 k 次操作后，你可能获得的最大分数
     */
    long maxKelements(int[] nums, int k);

    /**
     * 6285. 根据规则将箱子分类
     *
     * @param length 四个整数之一 length
     * @param width  四个整数之一 width
     * @param height 四个整数之一 height
     * @param mass   四个整数之一 mass
     * @return 返回一个表示箱子类别的字符串
     */
    String categorizeBox(int length, int width, int height, int mass);

    /**
     * 6291. 数组元素和与数字和的绝对差
     *
     * @param nums 一个正整数数组 nums
     * @return 返回元素和与数字和的绝对差
     */
    int differenceOfSum(int[] nums);

    /**
     * 6300. 最小公共值
     *
     * @param nums1 一个整数数组 nums1
     * @param nums2 一个整数数组 nums2
     * @return 返回两个数组的最小公共整数
     */
    int getCommon(int[] nums1, int[] nums2);

    /**
     * 6275. 使数组中所有元素相等的最小操作数 II
     *
     * @param nums1 一个整数数组 nums1
     * @param nums2 一个整数数组 nums2
     * @param k     一个整数 k
     * @return 返回使 nums1 等于 nums2 的最少操作数。如果没办法让它们相等,请你返回 -1
     */
    long minOperations(int[] nums1, int[] nums2, int k);

    /**
     * 6296. 交替数字和
     *
     * @param n 一个正整数 n
     * @return 返回所有数字及其对应符号的和
     */
    int alternateDigitSum(int n);

    /**
     * 6337. 统计桌面上的不同数字
     *
     * @param n 一个正整数 n
     * @return 返回在 10^9 天之后，出现在桌面上的不同整数的数目
     */
    int distinctIntegers(int n);

    /**
     * 6338. 猴子碰撞的方法数
     *
     * @param n 有一个正凸多边形,其上共有 n 个顶点。顶点按顺时针方向从 0 到 n - 1 依次编号
     * @return 返回猴子至少发生一次碰撞的移动方法数。由于答案可能非常大，请返回对 10^9+7 取余后的结果
     */
    int monkeyMove(int n);

    /**
     * 6303. 分割数组中数字的数位
     *
     * @param nums 一个正整数数组 nums
     * @return 返回一个数组 answer
     */
    int[] separateDigits(int[] nums);

    /**
     * 6304. 从一个范围内选择最多整数 I
     *
     * @param banned 一个整数数组 banned
     * @param n      一个整数 n
     * @param maxSum 一个整数 maxSum
     * @return 返回按照上述规则最多可以选择的整数数目
     */
    int maxCount(int[] banned, int n, int maxSum);

    /**
     * 6348. 从数量最多的堆取走礼物
     *
     * @param gifts 一个整数数组 gifts, 表示各堆礼物的数量。
     * @param k     k 秒
     * @return 返回在 k 秒后剩下的礼物数量
     */
    long pickGifts(int[] gifts, int k);

    /**
     * 6347. 统计范围内的元音字符串数
     *
     * @param words   一个下标从 0 开始的字符串数组 words
     * @param queries 一个二维整数数组 queries
     * @return 返回一个整数数组, 其中数组的第 i 个元素对应第 i 个查询的答案。
     */
    int[] vowelStrings(String[] words, int[][] queries);

    /**
     * 6354. 找出数组的串联值
     *
     * @param nums 一个下标从 0 开始的整数数组 nums
     * @return 返回执行完所有操作后 nums 的串联值
     */
    long findTheArrayConcVal(int[] nums);

    /**
     * 6355. 统计公平数对的数目
     *
     * @param nums  一个下标从 0 开始、长度为 n 的整数数组 nums
     * @param lower 一个整数 lower
     * @param upper 一个整数 upper
     * @return 返回公平数对的数目
     */
    long countFairPairs(int[] nums, int lower, int upper);
}
