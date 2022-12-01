/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set.impl;

import cn.leetcode.set.FirstHundred;
import cn.leetcode.utils.ListNode;
import cn.leetcode.utils.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * set.impl.OneHundredthImpl
 *
 * @author XinYuXinYuan
 * @since 2022/11/15 21:31
 */
public class FirstHundredImpl implements FirstHundred {
    /**
     * 1. 两数之和
     *
     * @param nums   给定一个整数数组 nums
     * @param target 给定一个整数目标值 target
     * @return 返回该数组中和为目标值 target 的那两个整数，并返回它们的数组下标。
     */
    @Override
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            int num = nums[i];
            if (map.containsKey(num) && num * 2 == target) {
                return new int[]{i, map.get(num)};
            }
            map.put(num, i);
            int another = target - num;
            if (num != another && map.containsKey(another)) {
                return new int[]{i, map.get(another)};
            }
        }
        return new int[2];
    }

    /**
     * 2. 两数相加
     *
     * @param l1 给你两个非空的链表，表示两个非负的整数。
     *           它们每位数字都是按照逆序的方式存储的，并且每个节点只能存储一位数字
     * @param l2 给你两个非空的链表，表示两个非负的整数。
     *           它们每位数字都是按照逆序的方式存储的，并且每个节点只能存储一位数字
     * @return 返回一个将两个数相加，并以相同形式表示和的链表
     */
    @Override
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;
        int carry = 0;
        while (l1 != null || l2 != null) {
            int oneValue = l1 != null ? l1.val : 0;
            int twoValue = l2 != null ? l2.val : 0;
            int sum = oneValue + twoValue + carry;
            if (tail == null) {
                head = new ListNode(sum % 10);
                tail = head;
            } else {
                tail.next = new ListNode(sum % 10);
                tail = tail.next;
            }
            carry = sum / 10;
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
        if (carry != 0) {
            tail.next = new ListNode(carry);
        }
        return head;
    }

    /**
     * 3. 无重复字符的最长子串
     *
     * @param s 给定一个字符串 s
     * @return 返回其中不含有重复字符的最长子串的长度。
     */
    @Override
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> distinct = new HashMap<>();
        int ans = 0;
        int left = 0;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (distinct.containsKey(c)) {
                left = Math.max(left, distinct.get(c) + 1);
            }
            distinct.put(c, i);
            ans = Math.max(ans, i - left + 1);
        }
        return ans;
    }

    /**
     * 4. 寻找两个正序数组的中位数
     *
     * @param nums1 给定大小为 m 的正序（从小到大）数组 nums1
     * @param nums2 给定大小为 n 的正序（从小到大）数组 nums2
     * @return 返回这两个正序数组的中位数
     */
    @Override
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return 0;
    }

    /**
     * 5. 最长回文子串
     *
     * @param s 给你一个字符串 s
     * @return 找到 s 中最长的回文子串
     */
    @Override
    public String longestPalindrome(String s) {
        int length = s.length();
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < i + 1; j++) {
                String sub = s.substring(j, j + length - i);
                if (!"".equals(sub) && isPalindrome(sub)) {
                    return sub;
                }
            }
        }
        return s;
    }

    private boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                break;
            }
            left++;
            right--;
        }
        return left >= right;
    }

    /**
     * 6. Z 字形变换
     *
     * @param s       给定一个字符串 s
     * @param numRows 给定一个行数 numRows
     * @return 以从上往下、从左到右进行 Z 字形排列。之后，你的输出需要从左往右逐行读取，产生出一个新的字符串
     */
    @Override
    public String convert(String s, int numRows) {
        return null;
    }

    /**
     * 7. 整数反转
     *
     * @param x 给你一个 32 位的有符号整数 x
     * @return 返回将 x 中的数字部分反转后的结果
     */
    @Override
    public int reverse(int x) {
        return 0;
    }

    /**
     * 9. 回文数
     *
     * @param x 给你一个整数 x
     * @return 如果 x 是一个回文整数，返回 true ；否则，返回 false
     */
    @Override
    public boolean isPalindrome(int x) {
        if (x != 0 && x % 10 == 0 || x < 0) {
            return false;
        }
        int half = 0;
        while (half < x) {
            half = half * 10 + x % 10;
            x /= 10;
        }
        return half / 10 == x || half == x;
    }

    /**
     * 10. 正则表达式匹配
     *
     * @param s 目标字符串
     * @param p 匹配模式
     * @return 匹配结果
     */
    @Override
    public boolean isMatch(String s, String p) {
        // todo
        return false;
    }

    /**
     * 15. 三数之和
     *
     * @param nums Given an integer array nums
     * @return All the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j !=k, and nums[i] +
     * nums[j] + nums[k] == 0.
     */
    @Override
    public List<List<Integer>> threeSum(int[] nums) {
        int length = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < length - 2; i++) {
            int left = i + 1;
            int right = length - 1;
            while (left < right) {
                if (nums[left] + nums[right] > -nums[i]) {
                    right--;
                } else if (nums[left] + nums[right] < -nums[i]) {
                    left++;
                } else {
                    List<Integer> tri = new ArrayList<>();
                    for (int j : new int[]{i, left, right}) {
                        tri.add(nums[j]);
                    }
                    if (!ans.contains(tri)) {
                        ans.add(tri);
                    }
                    right--;
                    left++;
                }
            }
        }
        return ans;
    }

    /**
     * 16. 最接近的三数之和
     *
     * @param nums   Given an integer array nums of length n
     * @param target An integer
     * @return The sum of the three integer
     */
    @Override
    public int threeSumClosest(int[] nums, int target) {
        int length = nums.length;
        int sum = 0;
        int difference = Integer.MAX_VALUE;
        Arrays.sort(nums);
        for (int i = 0; i < length - 2; i++) {
            int left = i + 1;
            int right = length - 1;
            while (left < right) {
                int value = nums[i] + nums[left] + nums[right];
                if (difference > Math.abs(value - target)) {
                    difference = Math.abs(value - target);
                    sum = value;
                }
                if (value > target) {
                    right--;
                } else if (value < target) {
                    left++;
                } else {
                    return target;
                }
            }
        }
        return sum;
    }

    /**
     * 18. 四数之和
     *
     * @param nums   An array of n integers nums
     * @param target A target value
     * @return Non-repeated quadruples that meet conditions
     */
    @Override
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        int length = nums.length;
        for (int i = 0; i < length - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if ((long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > target) {
                break;
            }
            if ((long) nums[i] + nums[length - 3] + nums[length - 2] + nums[length - 1] < target) {
                continue;
            }
            for (int j = i + 1; j < length - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                if ((long) nums[j] + nums[j + 1] + nums[j + 2] + nums[i] > target) {
                    break;
                }
                if ((long) nums[i] + nums[j] + nums[length - 2] + nums[length - 1] < target) {
                    continue;
                }
                int left = j + 1;
                int right = length - 1;
                while (left < right) {
                    int sum = nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum > target) {
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        List<Integer> qua = new ArrayList<>();
                        for (int index : new int[]{i, j, left, right}) {
                            qua.add(nums[index]);
                        }
                        if (!ans.contains(qua)) {
                            ans.add(qua);
                        }
                        left++;
                        right--;
                    }
                }
            }
        }
        return ans;
    }

    /**
     * 32. 最长有效括号
     *
     * @param s 给你一个只包含 '(' 和 ')' 的字符串s
     * @return 返回最长有效（格式正确且连续）括号子串的长度
     */
    @Override
    public int longestValidParentheses(String s) {
        // todo
        return 0;
    }

    /**
     * 45. 跳跃游戏 II
     *
     * @param nums An integer array nums
     * @return The least time of jump
     */
    @Override
    public int jump(int[] nums) {
        int length = nums.length - 1;
        int end = 0;
        int cnt = 0;
        int max = 0;
        for (int i = 0; i < length; i++) {
            max = Math.max(max, i + nums[i]);
            if (i == end) {
                end = max;
                cnt++;
            }
        }
        return cnt;
    }

    /**
     * 55. 跳跃游戏
     *
     * @param nums A integer nums
     * @return if you can reach the last index return true, or false otherwise.
     */
    @Override
    public boolean canJump(int[] nums) {
        int length = nums.length;
        int maxJump = 0;
        for (int i = 0; i < length; i++) {
            if (i > maxJump) {
                return false;
            }
            if (i + nums[i] > maxJump) {
                maxJump = i + nums[i];
            }
            if (maxJump >= length) {
                return true;
            }
        }
        return false;
    }

    /**
     * 67. 二进制求和
     *
     * @param a One of the binary String
     * @param b One of the binary String
     * @return The sum of two binary String
     */
    @Override
    public String addBinary(String a, String b) {
        int len1 = a.length();
        int len2 = b.length();
        int length = Math.max(len1, len2);
        StringBuilder ans = new StringBuilder();
        int carry = 0;
        for (int i = 0; i < length; i++) {
            carry += i < len1 ? (a.charAt(len1 - 1 - i) - '0') : 0;
            carry += i < len2 ? (b.charAt(len2 - 1 - i) - '0') : 0;
            ans.append(carry % 2);
            carry /= 2;
        }
        if (carry == 1) {
            ans.append(1);
        }
        return ans.reverse().toString();
    }

    /**
     * 94. 二叉树的中序遍历
     *
     * @param root The root node of a binary tree
     * @return The result of the middle order traversal
     */
    @Override
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while (root != null) {
            if (root.left == null) {
                ans.add(root.val);
                root = root.right;
            } else {
                TreeNode predecessor = root.left;
                while (predecessor.right != null && predecessor.right != root) {
                    predecessor = predecessor.right;
                }
                if (predecessor.right == null) {
                    predecessor.right = root;
                    root = root.left;
                } else {
                    ans.add(root.val);
                    predecessor.right = null;
                    root = root.right;
                }
            }
        }
        return ans;
    }
}
