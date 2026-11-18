/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set;

import cn.leetcode.utils.ListNode;
import cn.leetcode.utils.TreeNode;

import java.util.List;

/**
 * set.ISolution
 *
 * @author xinyuxinyuan
 * @since 2022/11/2
 */
public interface Others {
    /**
     * 1796. 字符串中第二大的数字
     *
     * @param s 一个混合字符串 s
     * @return 返回 s 中 第二大 的数字，如果不存在第二大的数字，请你返回 -1
     */
    int secondHighest(String s);

    /**
     * 1801. 积压订单中的订单总数
     *
     * @param orders 一个二维整数数组 orders,
     *               其中每个 orders[i] = [price, amount, orderType]表示有 amount 笔类型为 orderType 、价格为 price 的订单
     * @return 返回积压订单中的订单总数
     */
    int getNumberOfBacklogOrders(int[][] orders);

    /**
     * 1805. 字符串中不同整数的数目
     *
     * @param word 给你一个字符串 word ,该字符串由数字和小写英文字母组成
     * @return 返回对 word 完成替换后形成的不同整数的数目
     */
    int numDifferentIntegers(String word);

    /**
     * 1806. 还原排列的最少操作步数
     *
     * @param n 一个偶数 n
     * @return 返回最小的非零操作步数
     */
    int reinitializePermutation(int n);

    /**
     * 1807. 替换字符串中的括号内容
     *
     * @param s         一个字符串 s, 它包含一些括号对, 每个括号中包含一个非空的键
     * @param knowledge 二维字符串数组 knowledge 表示键和对应的值
     * @return 返回替换所有括号对后的结果字符串
     */
    String evaluate(String s, List<List<String>> knowledge);

    /**
     * 1812. 判断国际象棋棋盘中一个格子的颜色
     *
     * @param coordinates 给你一个字符串坐标 coordinates,表示国际象棋棋盘中一个格子的坐标
     * @return 如果所给格子的颜色是白色，请你返回 true，如果是黑色，请返回 false
     */
    boolean squareIsWhite(String coordinates);

    /**
     * 1813. 句子相似性 III
     *
     * @param sentence1 一个句子 sentence1
     * @param sentence2 一个句子 sentence2
     * @return 如果 sentence1 和 sentence2 是相似的,返回 true ,否则返回 false
     */
    boolean areSentencesSimilar(String sentence1, String sentence2);

    /**
     * 1814. 统计一个数组中好对子的数目
     *
     * @param nums 一个数组 nums
     * @return 返回好下标对的数目
     */
    int countNicePairs(int[] nums);

    /**
     * 1817. 查找用户活跃分钟数
     *
     * @param logs 一个二维整数数组 logs 表示日志
     * @param k    统计结果是一个长度为 k 且下标从 1 开始计数的数组 answer
     * @return 返回上面描述的答案数组 answer
     */
    int[] findingUsersActiveMinutes(int[][] logs, int k);

    /**
     * 1823. 找出游戏的获胜者
     *
     * @param n The number of partners
     * @param k Count the next k friends in the clockwise direction
     * @return The winner of the game
     */
    int findTheWinner(int n, int k);

    /**
     * 1827. 最少操作使数组递增
     *
     * @param nums 一个整数数组 nums
     * @return 返回使 nums 严格递增的最少操作次数
     */
    int minOperations(int[] nums);

    /**
     * 1828. 统计一个圆中点的数目
     *
     * @param points  一个数组 points
     * @param queries 一个数组 queries
     * @return 返回一个数组 answer ,其中 answer[j]是第 j 个查询的答案
     */
    int[] countPoints(int[][] points, int[][] queries);

    /**
     * 1832. 判断句子是否为全字母句
     *
     * @param sentence 一个仅由小写英文字母组成的字符串 sentence
     * @return 判断 sentence 是否为全字母句
     */
    boolean checkIfPangram(String sentence);

    /**
     * 1945. 字符串转化后的各位数字之和
     *
     * @param s 一个由小写字母组成的字符串 s
     * @param k 一个整数 k
     * @return 返回执行上述操作后得到的结果整数
     */
    int getLucky(String s, int k);

    /**
     * 1971. 寻找图中是否存在路径
     *
     * @param n           一个具有 n 个顶点的双向图
     * @param edges       图中的边用一个二维整数数组 edges 表示
     * @param source      顶点 source
     * @param destination 顶点 destination
     * @return 是否存在从顶点 source 开始，到顶点 destination 结束的有效路径
     */
    boolean validPath(int n, int[][] edges, int source, int destination);

    /**
     * 2011. 执行操作后的变量值
     *
     * @param operations 一个字符串数组 operations
     * @return 返回执行所有操作后，X 的最终值
     */
    int finalValueAfterOperations(String[] operations);

    /**
     * 2024. 考试的最大困扰度
     *
     * @param answerKey String of answers
     * @param k         the time of operation
     * @return the number of a series of 'T' or 'F'
     */
    int maxConsecutiveAnswers(String answerKey, int k);

    /**
     * 2027. 转换字符串的最少操作次数
     *
     * @param s s
     * @return Return the minimum number of moves required so that all the characters of s are converted to 'O'.
     */
    int minimumMoves(String s);

    /**
     * 2028. 找出缺失的观测数据
     *
     * @param rolls 剩余 m 次投掷的数据
     * @param mean  n + m 次投掷数据的平均值
     * @param n     缺失的数量
     * @return 缺失的观测数据
     */
    int[] missingRolls(int[] rolls, int mean, int n);

    /**
     * 2032. 至少在两个数组中出现的值
     *
     * @param nums1 三个整数数组 nums1
     * @param nums2 三个整数数组 nums2
     * @param nums3 三个整数数组 nums3
     * @return 构造并返回一个 元素各不相同的数组，且由至少在两个数组中出现的所有值组成
     */
    List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3);

    /**
     * 2037. 使每位学生都有座位的最少移动次数
     *
     * @param seats    一个长度为 n 的数组 seats
     * @param students 一个长度为 n 的数组 students
     * @return 返回使所有学生都有座位坐的最少移动次数
     */
    int minMovesToSeat(int[] seats, int[] students);

    /**
     * 2042. 检查句子中的数字是否递增
     *
     * @param s 一个表示句子的字符串 s
     * @return 如果s 中的全部数字是否从左到右严格递增, 返回 true, 否则返回 false
     */
    boolean areNumbersAscending(String s);

    /**
     * 2160. 拆分数位后四位数字的最小和
     *
     * @param num num
     * @return Return the minimum possible sum of new1 and new2.
     */
    int minimumSum(int num);

    /**
     * 2161. 根据给定数字划分数组
     *
     * @param nums  An integer array nums that the index start from 0
     * @param pivot The integer
     * @return Result array after rearrangement of the nums array
     */
    int[] pivotArray(int[] nums, int pivot);

    /**
     * 2180. 统计各位数字之和为偶数的整数个数
     *
     * @param num 一个正整数 num
     * @return 返回小于或等于 num 且各位数字之和为偶数的正整数的数目
     */
    int countEven(int num);

    /**
     * 2185. 统计包含给定前缀的字符串
     *
     * @param words 一个字符串数组 words
     * @param pref  一个字符串 pref
     * @return 返回 words 中以 pref 作为 前缀 的字符串的数目
     */
    int prefixCount(String[] words, String pref);

    /**
     * 2206. 将数组划分成相等数对
     *
     * @param nums nums
     * @return Return true if nums can be divided into n pairs, otherwise return false.
     */
    boolean divideArray(int[] nums);

    /**
     * 2210. 统计数组中峰和谷的数量
     *
     * @param nums nums
     * @return Return the number of hills and valleys in nums.
     */
    int countHillValley(int[] nums);

    /**
     * 2283. 判断一个数的数字计数是否等于数位的值
     *
     * @param num 一个下标从 0 开始长度为 n 的字符串 num, 它只包含数字
     * @return 返回 true ,否则返回 false
     */
    boolean digitCount(String num);

    /**
     * 2287. 重排字符形成目标字符串
     *
     * @param s      字符串 s
     * @param target 字符串 target
     * @return 返回可以形成 target 的最大副本数
     */
    int rearrangeCharacters(String s, String target);

    /**
     * 2293. 极大极小游戏
     *
     * @param nums 一个下标从 0 开始的整数数组 nums ,其长度是 2 的幂
     * @return 返回 nums 中剩下的那个数字
     */
    int minMaxGame(int[] nums);

    /**
     * 2299. 强密码检验器 II
     *
     * @param password 一个字符串 password
     * @return password是一个强密码，返回 true，否则返回 false
     */
    boolean strongPasswordCheckerII(String password);

    /**
     * 2303. 计算应缴税款总额
     *
     * @param brackets 一个下标从 0 开始的二维整数数组 brackets
     * @param income   一个整数 income 表示总收入
     * @return 返回你需要缴纳的税款总额
     */
    double calculateTax(int[][] brackets, int income);

    /**
     * 2309. 兼具大小写的最好英文字母
     *
     * @param s 一个由英文字母组成的字符串 s
     * @return 找出并返回 s 中的最好英文字母
     */
    String greatestLetter(String s);

    /**
     * 2315. 统计星号
     *
     * @param s 一个字符串 s
     * @return 返回不在竖线对之间，s 中 '*' 的数目
     */
    int countAsterisks(String s);

    /**
     * 2319. 判断矩阵是否是一个 X 矩阵
     *
     * @param grid 一个大小为 n x n 的二维整数数组 grid
     * @return 如果 grid 是一个 X 矩阵 ，返回 true ；否则，返回 false
     */
    boolean checkXMatrix(int[][] grid);

    /**
     * 2325. 解密消息
     *
     * @param key     字符串 key 表示一个加密密钥
     * @param message 字符串 message 表示一段加密消息
     * @return 返回解密后的消息
     */
    String decodeMessage(String key, String message);

    /**
     * 2331. 计算布尔二叉树的值
     *
     * @param root 一棵完整二叉树的根 root
     * @return 返回根节点 root 的布尔运算值
     */
    boolean evaluateTree(TreeNode root);

    /**
     * 2335. 装满杯子需要的最短总时长
     *
     * @param amount 一个下标从 0 开始、长度为 3 的整数数组 amount
     * @return 返回装满所有杯子所需的最少秒数
     */
    int fillCups(int[] amount);

    /**
     * 2351. 第一个出现两次的字母
     *
     * @param s 一个由小写英文字母组成的字符串 s
     * @return 返回第一个出现两次的字母
     */
    char repeatedCharacter(String s);

    /**
     * 2487. 从链表中移除节点
     *
     * @param head 给你一个链表的头节点 head
     * @return 返回修改后链表的头节点 head
     */
    ListNode removeNodes(ListNode head);

    /**
     * 2488. 统计中位数为 K 的子数组
     *
     * @param nums 给你一个长度为 n 的数组 nums
     * @param k    给你一个正整数 k
     * @return 统计并返回 num 中的 中位数 等于 k 的非空子数组的数目
     */
    int countSubArrays(int[] nums, int k);
}
