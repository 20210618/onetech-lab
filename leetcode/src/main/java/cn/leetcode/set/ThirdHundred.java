/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set;

import cn.leetcode.utils.Node;
import cn.leetcode.utils.TreeNode;

import java.util.List;

/**
 * set.ThirdHundred
 *
 * @author XinYuXinYuan
 * @since 2022/11/24 21:49
 */
public interface ThirdHundred {
    /**
     * 201. 数字范围按位与
     *
     * @param left  An integer
     * @param right An integer
     * @return The bitwise AND of all numbers in this range, inclusive.
     */
    int rangeBitwiseAnd(int left, int right);

    /**
     * 202. 快乐数
     *
     * @param n 一个正整数 n
     * @return 如果 n 是快乐数 就返回 true ；不是，则返回 false
     */
    boolean isHappy(int n);

    /**
     * 204. 计数质数
     *
     * @param n Given a integer
     * @return The number of non-negative prime number less than n
     */
    int countPrimes(int n);

    /**
     * 226. 翻转二叉树
     *
     * @param root 入参
     * @return 二叉树反转后的根节点
     */
    TreeNode invertTree(TreeNode root);

    /**
     * 231. 2 的幂
     *
     * @param n Given an integer n
     * @return return true if it is a power of two. Otherwise, return false.
     */
    boolean isPowerOfTwo(int n);

    /**
     * 268. 丢失的数字
     *
     * @param nums Given an array nums containing n distinct numbers in the range [0, n]
     * @return return the only number in the range that is missing from the array.
     */
    int missingNumber(int[] nums);

    /**
     * 290. 单词规律
     *
     * @param pattern 规律 pattern
     * @param s       字符串 s
     * @return 判断 s 是否遵循相同的规律(完全匹配).
     */
    boolean wordPattern(String pattern, String s);

    /**
     * 383. 赎金信
     *
     * @param ransomNote ransomNote 能不能由 magazine 里面的字符构成.
     * @param magazine   magazine 中的每个字符只能在 ransomNote 中使用一次.
     * @return 返回 true, 否则返回 false
     */
    boolean canConstruct(String ransomNote, String magazine);

    /**
     * 389. 找不同
     *
     * @param s 给定两个字符串 s 和 t
     * @param t 字符串 t 由字符串 s 随机重排，然后在随机位置添加一个字母
     * @return 找出在 t 中被添加的字母
     */
    char findTheDifference(String s, String t);

    /**
     * 392. 判断子序列
     *
     * @param s 给定字符串 s
     * @param t 给定字符串 t
     * @return 判断 s 是否为 t 的子序列
     */
    boolean isSubsequence(String s, String t);

    /**
     * 401. 二进制手表
     *
     * @param turnedOn The number of LED on
     * @return Answer
     */
    List<String> readBinaryWatch(int turnedOn);

    /**
     * 404. 左叶子之和
     *
     * @param root 二叉树的根节点
     * @return 所有左叶子之和
     */
    int sumOfLeftLeaves(TreeNode root);

    /**
     * 409. 最长回文串
     *
     * @param s 入参
     * @return 最长的 回文串的长度
     */
    int longestPalindrome(String s);

    /**
     * 412. Fizz Buzz
     * answer[i] == "FizzBuzz" 如果 i 同时是 3 和 5 的倍数。
     * answer[i] == "Fizz" 如果 i 是 3 的倍数。
     * answer[i] == "Buzz" 如果 i 是 5 的倍数。
     * answer[i] == i （以字符串形式）如果上述条件全不满足。
     *
     * @param n 给你一个整数 n,找出从 1 到 n 各个整数的 Fizz Buzz 表示
     * @return 返回字符串数组answer(下标从 1 开始)
     */
    List<String> fizzBuzz(int n);

    /**
     * 429. N 叉树的层序遍历
     *
     * @param root The root of an n-ary tree
     * @return The level order traversal of its nodes' values
     */
    List<List<Integer>> levelOrder(Node root);

    /**
     * 433. 最小基因变化
     *
     * @param start a gene string
     * @param end   a gene string
     * @param bank  a gene bank that records all the valid gene mutations
     * @return the minimum number of mutations needed to mutate from start to end. If there is no such a mutation, return -1.
     */
    int minMutation(String start, String end, String[] bank);

    /**
     * 434. 字符串中的单词数
     *
     * @param s 字符串
     * @return 统计字符串中的单词个数
     */
    int countSegments(String s);

    /**
     * 442. 数组中重复的数据
     *
     * @param nums Given an integer array nums of length n
     * @return an array of all the integers that appears twice.
     */
    List<Integer> findDuplicates(int[] nums);

    /**
     * 450. 删除二叉搜索树中的节点
     *
     * @param root root
     * @param key  key
     * @return Return the root node reference (possibly updated) of the BST.
     */
    TreeNode deleteNode(TreeNode root, int key);

    /**
     * 455. 分发饼干
     *
     * @param g 孩子胃口值
     * @param s 尺寸
     * @return 最大数量的孩子
     */
    int findContentChildren(int[] g, int[] s);

    /**
     * 459. 重复的子字符串
     *
     * @param s 给定一个非空的字符串 s
     * @return 检查是否可以通过由它的一个子串重复多次构成
     */
    boolean repeatedSubstringPattern(String s);

    /**
     * 462. 最少移动次数使数组元素相等 II
     *
     * @param nums Given an integer array nums of size n
     * @return return the minimum number of moves required to make all array elements equal.
     */
    int minMoves2(int[] nums);

    /**
     * 463. 岛屿的周长
     *
     * @param grid 二维网格地图
     * @return 岛屿的周长
     */
    int islandPerimeter(int[][] grid);

    /**
     * 467. 环绕字符串中唯一的子字符串
     *
     * @param p Given a string p
     * @return return the number of unique non-empty substrings of p are present in s
     */
    int findSubstringInWraproundString(String p);

    /**
     * 468. 验证IP地址
     *
     * @param queryIp queryIP
     * @return return "IPv4" if IP is a valid IPv4 address, "IPv6" if IP is a valid IPv6 address or "Neither" if IP is not a correct IP of any type.
     */
    String validIPAddress(String queryIp);

    /**
     * 473. 火柴拼正方形
     *
     * @param matchsticks matchsticks
     * @return Return true if you can make this square and false otherwise.
     */
    boolean makesquare(int[] matchsticks);

    /**
     * 481. 神奇字符串
     *
     * @param n 给你一个整数 n
     * @return 返回在神奇字符串 s 的前 n 个数字中 1 的数目。
     */
    int magicalString(int n);

    /**
     * 482. 密钥格式化
     *
     * @param s 给定一个许可密钥字符串 s,仅由字母、数字字符和破折号组成.字符串由 n 个破折号分成 n + 1 组
     * @param k 一个整数 k
     * @return 返回 重新格式化的许可密钥
     */
    String licenseKeyFormatting(String s, int k);
}
