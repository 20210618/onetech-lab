/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set;

import cn.leetcode.utils.ListNode;
import cn.leetcode.utils.TreeNode;

import java.util.List;

/**
 * set.OneHundredth
 *
 * @author XinYuXinYuan
 * @since 2022/11/15 21:31
 */
public interface FirstHundred {
    /**
     * 1. 两数之和
     *
     * @param nums   给定一个整数数组 nums
     * @param target 给定一个整数目标值 target
     * @return 返回该数组中和为目标值 target 的那两个整数，并返回它们的数组下标。
     */
    int[] twoSum(int[] nums, int target);

    /**
     * 2. 两数相加
     *
     * @param l1 给你两个非空的链表，表示两个非负的整数。
     *           它们每位数字都是按照逆序的方式存储的，并且每个节点只能存储一位数字
     * @param l2 给你两个非空的链表，表示两个非负的整数。
     *           它们每位数字都是按照逆序的方式存储的，并且每个节点只能存储一位数字
     * @return 返回一个将两个数相加，并以相同形式表示和的链表
     */
    ListNode addTwoNumbers(ListNode l1, ListNode l2);

    /**
     * 3. 无重复字符的最长子串
     *
     * @param s 给定一个字符串 s
     * @return 返回其中不含有重复字符的最长子串的长度。
     */
    int lengthOfLongestSubstring(String s);

    /**
     * 4. 寻找两个正序数组的中位数
     *
     * @param nums1 给定大小为 m 的正序（从小到大）数组 nums1
     * @param nums2 给定大小为 n 的正序（从小到大）数组 nums2
     * @return 返回这两个正序数组的中位数
     */
    double findMedianSortedArrays(int[] nums1, int[] nums2);

    /**
     * 5. 最长回文子串
     *
     * @param s 给你一个字符串 s
     * @return 找到 s 中最长的回文子串
     */
    String longestPalindrome(String s);

    /**
     * 6. Z 字形变换
     *
     * @param s       给定一个字符串 s
     * @param numRows 给定一个行数 numRows
     * @return 以从上往下、从左到右进行 Z 字形排列。之后，你的输出需要从左往右逐行读取，产生出一个新的字符串
     */
    String convert(String s, int numRows);

    /**
     * 7. 整数反转
     *
     * @param x 给你一个 32 位的有符号整数 x
     * @return 返回将 x 中的数字部分反转后的结果
     */
    int reverse(int x);

    /**
     * 9. 回文数
     *
     * @param x 给你一个整数 x
     * @return 如果 x 是一个回文整数，返回 true ；否则，返回 false
     */
    boolean isPalindrome(int x);

    /**
     * 10. 正则表达式匹配
     *
     * @param s 目标字符串
     * @param p 匹配模式
     * @return 匹配结果
     */
    boolean isMatch(String s, String p);

    /**
     * 15. 三数之和
     *
     * @param nums Given an integer array nums
     * @return All the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j !=k, and nums[i] +
     * nums[j] + nums[k] == 0.
     */
    List<List<Integer>> threeSum(int[] nums);

    /**
     * 16. 最接近的三数之和
     *
     * @param nums   Given an integer array nums of length n
     * @param target An integer
     * @return The sum of the three integer
     */
    int threeSumClosest(int[] nums, int target);

    /**
     * 18. 四数之和
     *
     * @param nums   An array of n integers nums
     * @param target A target value
     * @return Non-repeated quadruples that meet conditions
     */
    List<List<Integer>> fourSum(int[] nums, int target);

    /**
     * 32. 最长有效括号
     *
     * @param s 给你一个只包含 '(' 和 ')' 的字符串s
     * @return 返回最长有效（格式正确且连续）括号子串的长度
     */
    int longestValidParentheses(String s);

    /**
     * 45. 跳跃游戏 II
     *
     * @param nums An integer array nums
     * @return The least time of jump
     */
    int jump(int[] nums);

    /**
     * 55. 跳跃游戏
     *
     * @param nums A integer nums
     * @return if you can reach the last index return true, or false otherwise.
     */
    boolean canJump(int[] nums);

    /**
     * 67. 二进制求和
     *
     * @param a One of the binary String
     * @param b One of the binary String
     * @return The sum of two binary String
     */
    String addBinary(String a, String b);

    /**
     * 94. 二叉树的中序遍历
     *
     * @param root The root node of a binary tree
     * @return The result of the middle order traversal
     */
    List<Integer> inorderTraversal(TreeNode root);
}
