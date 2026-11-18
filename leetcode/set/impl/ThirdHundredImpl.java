/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set.impl;

import cn.leetcode.set.ThirdHundred;
import cn.leetcode.utils.CommonUtils;
import cn.leetcode.utils.Node;
import cn.leetcode.utils.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * set.impl.ThirdHundredImpl
 *
 * @author XinYuXinYuan
 * @since 2022/11/24 21:49
 */
public class ThirdHundredImpl implements ThirdHundred {
    /**
     * 201. 数字范围按位与
     *
     * @param left  An integer
     * @param right An integer
     * @return The bitwise AND of all numbers in this range, inclusive.
     */
    @Override
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left != right) {
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift;
    }

    /**
     * 202. 快乐数
     *
     * @param n 一个正整数 n
     * @return 如果 n 是快乐数 就返回 true ；不是，则返回 false
     */
    @Override
    public boolean isHappy(int n) {
        Set<Integer> circle = new HashSet<>(Arrays.asList(4, 16, 37, 58, 89, 145, 42, 20));
        while (n != 1) {
            int sum = 0;
            while (n > 0) {
                sum += (n % 10) * (n % 10);
                n /= 10;
            }
            n = sum;
            if (circle.contains(n)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 204. 计数质数
     *
     * @param n Given a integer
     * @return The number of non-negative prime number less than n
     */
    @Override
    public int countPrimes(int n) {
        int sum = 0;
        int[] isPrime = new int[n];
        Arrays.fill(isPrime, 1);
        for (int i = 2; i < n; i++) {
            if (isPrime[i] == 1) {
                sum++;
                // 不要写成i < n / i，这里如果结果小于n，则下面的式子自然成立。
                if ((long) i * i < n) {
                    for (int j = i * i; j < n; j += i) {
                        isPrime[j] = 0;
                    }
                }
            }
        }
        return sum;
    }

    /**
     * 226. 翻转二叉树
     *
     * @param root 入参
     * @return 二叉树反转后的根节点
     */
    @Override
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    /**
     * 231. 2 的幂
     *
     * @param n Given an integer n
     * @return return true if it is a power of two. Otherwise, return false.
     */
    @Override
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (1 << 30) % n == 0;
    }

    /**
     * 268. 丢失的数字
     *
     * @param nums Given an array nums containing n distinct numbers in the range [0, n]
     * @return return the only number in the range that is missing from the array.
     */
    @Override
    public int missingNumber(int[] nums) {
        int ans = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            ans = ans ^ nums[i] ^ i;
        }
        return ans ^ length;
    }

    /**
     * 290. 单词规律
     *
     * @param pattern 规律 pattern
     * @param s       字符串 s
     * @return 判断 s 是否遵循相同的规律(完全匹配).
     */
    @Override
    public boolean wordPattern(String pattern, String s) {
        Map<Character, String> match = new HashMap<>();
        Map<String, Character> reverse = new HashMap<>();
        int index = 0;
        int length = s.length();
        for (char ch : pattern.toCharArray()) {
            if (index >= length) {
                return false;
            }
            if (match.containsKey(ch)) {
                String tmp = match.get(ch);
                if (index + tmp.length() - 1 >= length || !tmp.equals(s.substring(index, index + tmp.length()))) {
                    return false;
                }
                index += tmp.length() + 1;
            } else {
                StringBuilder word = new StringBuilder();
                while (index < length) {
                    char val = s.charAt(index++);
                    if (val == ' ') {
                        break;
                    }
                    word.append(val);
                }
                String tmp = word.toString();
                match.put(ch, tmp);
                if (reverse.containsKey(tmp) && reverse.get(tmp) != ch) {
                    return false;
                }
                reverse.put(tmp, ch);
            }
        }
        return index >= length;
    }

    /**
     * 383. 赎金信
     *
     * @param ransomNote ransomNote 能不能由 magazine 里面的字符构成.
     * @param magazine   magazine 中的每个字符只能在 ransomNote 中使用一次.
     * @return 返回 true, 否则返回 false
     */
    @Override
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] alpha = new int[26];
        for (char ch : magazine.toCharArray()) {
            alpha[ch - 'a']++;
        }
        for (char ch : ransomNote.toCharArray()) {
            if (--alpha[ch - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 389. 找不同
     *
     * @param s 给定两个字符串 s 和 t
     * @param t 字符串 t 由字符串 s 随机重排，然后在随机位置添加一个字母
     * @return 找出在 t 中被添加的字母
     */
    @Override
    public char findTheDifference(String s, String t) {
        int ans = 0;
        for (char key : s.toCharArray()) {
            ans ^= key;
        }
        for (char key : t.toCharArray()) {
            ans ^= key;
        }
        return (char) ans;
    }

    /**
     * 392. 判断子序列
     *
     * @param s 给定字符串 s
     * @param t 给定字符串 t
     * @return 判断 s 是否为 t 的子序列
     */
    @Override
    public boolean isSubsequence(String s, String t) {
        int index = 0;
        for (char key : t.toCharArray()) {
            if (index == s.length()) {
                return true;
            }
            if (key == s.charAt(index)) {
                index++;
            }
        }
        return index == s.length();
    }

    /**
     * 401. 二进制手表
     *
     * @param turnedOn The number of LED on
     * @return Answer
     */
    @Override
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < 1024; i++) {
            int hour = i >> 6;
            int minute = i & 63;
            if (hour < 12 && minute < 60 && Integer.bitCount(i) == turnedOn) {
                ans.add(hour + ":" + (minute < 10 ? "0" : "") + minute);
            }
        }
        return ans;
    }

    /**
     * 404. 左叶子之和
     *
     * @param root 二叉树的根节点
     * @return 所有左叶子之和
     */
    @Override
    public int sumOfLeftLeaves(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int sum = 0;
        if (root.left != null) {
            sum += root.left.left == null && root.left.right == null ? root.left.val : sumOfLeftLeaves(root.left);
        }
        if (root.right != null) {
            sum += sumOfLeftLeaves(root.right);
        }
        return sum;
    }

    /**
     * 409. 最长回文串
     *
     * @param s 入参
     * @return 最长的 回文串的长度
     */
    @Override
    public int longestPalindrome(String s) {
        int sum = 0;
        final int size = 128;
        int[] alpha = new int[size];
        for (char ch : s.toCharArray()) {
            alpha[ch]++;
        }
        for (int index : alpha) {
            sum += index / 2 * 2;
            if (sum % 2 == 0 && index % 2 != 0) {
                sum++;
            }
        }
        return sum;
    }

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
    @Override
    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if ((i + 1) % 15 == 0) {
                ans.add("FizzBuzz");
            } else if ((i + 1) % 3 == 0) {
                ans.add("Fizz");
            } else if ((i + 1) % 5 == 0) {
                ans.add("Buzz");
            } else {
                ans.add(i + 1 + "");
            }
        }
        return ans;
    }

    /**
     * 429. N 叉树的层序遍历
     *
     * @param root The root of an n-ary tree
     * @return The level order traversal of its nodes' values
     */
    @Override
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size && !queue.isEmpty(); i++) {
                Node cur = queue.poll();
                cur.children.forEach(queue::offer);
                level.add(cur.val);
            }
            ans.add(level);
        }
        return ans;
    }

    /**
     * 433. 最小基因变化
     *
     * @param start a gene string
     * @param end   a gene string
     * @param bank  a gene bank that records all the valid gene mutations
     * @return the minimum number of mutations needed to mutate from start to end. If there is no such a mutation, return -1.
     */
    @Override
    public int minMutation(String start, String end, String[] bank) {
        // TODO
        return 0;
    }

    /**
     * 434. 字符串中的单词数
     *
     * @param s 字符串
     * @return 统计字符串中的单词个数
     */
    @Override
    public int countSegments(String s) {
        int ans = 0;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            if ((i == 0 || s.charAt(i - 1) == ' ') && s.charAt(i) != ' ') {
                ans++;
            }
        }
        return ans;
    }

    /**
     * 442. 数组中重复的数据
     *
     * @param nums Given an integer array nums of length n
     * @return an array of all the integers that appears twice.
     */
    @Override
    public List<Integer> findDuplicates(int[] nums) {
        int length = nums.length;
        for (int i = 0; i < length; ++i) {
            while (nums[i] != nums[nums[i] - 1]) {
                int tmp = nums[i];
                nums[i] = nums[i] + nums[nums[i] - 1];
                nums[tmp - 1] = nums[i] - nums[tmp - 1];
                nums[i] = nums[i] - nums[tmp - 1];
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < length; ++i) {
            if (nums[i] - 1 != i) {
                ans.add(nums[i]);
            }
        }
        return ans;
    }

    /**
     * 450. 删除二叉搜索树中的节点
     *
     * @param root root
     * @param key  key
     * @return Return the root node reference (possibly updated) of the BST.
     */
    @Override
    public TreeNode deleteNode(TreeNode root, int key) {
        // TODO
        return null;
    }

    /**
     * 455. 分发饼干
     *
     * @param g 孩子胃口值
     * @param s 尺寸
     * @return 最大数量的孩子
     */
    @Override
    public int findContentChildren(int[] g, int[] s) {
        int amount = 0;
        int sizeG = g.length;
        int index = s.length - 1;
        Arrays.sort(g);
        Arrays.sort(s);
        for (int i = sizeG - 1; i >= 0; i--) {
            if (index >= 0 && s[index] >= g[i]) {
                index--;
                amount++;
            }
        }
        return amount;
    }

    /**
     * 459. 重复的子字符串
     *
     * @param s 给定一个非空的字符串 s
     * @return 检查是否可以通过由它的一个子串重复多次构成
     */
    @Override
    public boolean repeatedSubstringPattern(String s) {
        int length = s.length();
        for (int i = 1; i < length; i++) {
            if (length % i == 0 && s.substring(0, i).repeat(length / i).equals(s)) {
                return true;
            }
        }
        return (s + s).indexOf(s, 1) != s.length();
    }

    /**
     * 462. 最少移动次数使数组元素相等 II
     *
     * @param nums Given an integer array nums of size n
     * @return return the minimum number of moves required to make all array elements equal.
     */
    @Override
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int value = nums[nums.length / 2];
        int cnt = 0;
        for (int num : nums) {
            cnt += Math.abs(value - num);
        }
        return cnt;
    }

    /**
     * 463. 岛屿的周长
     *
     * @param grid 二维网格地图
     * @return 岛屿的周长
     */
    @Override
    public int islandPerimeter(int[][] grid) {
        int sum = 0;
        int row = grid.length;
        int col = grid[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 1) {
                    sum += CommonUtils.judgeEdge(grid, i, j);
                }
            }
        }
        return sum;
    }

    /**
     * 467. 环绕字符串中唯一的子字符串
     *
     * @param p Given a string p
     * @return return the number of unique non-empty substrings of p are present in s
     */
    @Override
    public int findSubstringInWraproundString(String p) {
        int cnt = 0;
        int[] dp = new int[26];
        int length = p.length();
        for (int i = 0; i < length; i++) {
            char ch = p.charAt(i);
            if (i > 0 && (ch - p.charAt(i - 1) + 26) % 26 == 1) {
                cnt++;
            } else {
                cnt = 1;
            }
            dp[ch - 'a'] = Math.max(dp[ch - 'a'], cnt);
        }
        return Arrays.stream(dp).sum();
    }

    /**
     * 468. 验证IP地址
     *
     * @param queryIp queryIP
     * @return return "IPv4" if IP is a valid IPv4 address, "IPv6" if IP is a valid IPv6 address or "Neither" if IP is not a correct IP of any type.
     */
    @Override
    public String validIPAddress(String queryIp) {
        if (queryIp.indexOf(':') != -1) {
            String[] ipv6 = queryIp.split(":");
            if (ipv6.length != 8 || queryIp.endsWith(":")) {
                return "Neither";
            }
            for (String val : ipv6) {
                if (val.length() < 1 || val.length() > 4) {
                    return "Neither";
                }
                for (char ch : val.toCharArray()) {
                    if (!Character.isDigit(ch) && "abcdef".indexOf(Character.toLowerCase(ch)) < 0) {
                        return "Neither";
                    }
                }
            }
            return "IPv6";
        }
        String[] ipv4 = queryIp.split("\\.");
        if (ipv4.length != 4 || queryIp.endsWith(".")) {
            return "Neither";
        }
        for (String val : ipv4) {
            int num = 0;
            for (char ch : val.toCharArray()) {
                if (!Character.isDigit(ch)) {
                    return "Neither";
                }
                num = num * 10 + ch - '0';
            }
            boolean isValid = num > 255 || !String.valueOf(num).equals(val) || num == 0 && val.length() > 1;
            if (isValid) {
                return "Neither";
            }
        }
        return "IPv6";
    }

    /**
     * 473. 火柴拼正方形
     *
     * @param matchsticks matchsticks
     * @return Return true if you can make this square and false otherwise.
     */
    @Override
    public boolean makesquare(int[] matchsticks) {
        // TODO
        return false;
    }

    /**
     * 481. 神奇字符串
     *
     * @param n 给你一个整数 n
     * @return 返回在神奇字符串 s 的前 n 个数字中 1 的数目。
     */
    @Override
    public int magicalString(int n) {
        if (n < 4) {
            return 1;
        }
        int[] s = new int[n];
        s[0] = '1';
        s[1] = '2';
        s[2] = '2';
        int i = 2;
        int j = 3;
        int ans = 0;
        while (j < n) {
            char num = s[j - 1] == '2' ? '1' : '2';
            int size = s[i] - '0';
            while (size > 0 && j < n) {
                s[j] = num;
                if (num == '1') {
                    ans++;
                }
                j++;
                size--;
            }
            i++;
        }
        return ans;
    }

    /**
     * 482. 密钥格式化
     *
     * @param s 给定一个许可密钥字符串 s,仅由字母、数字字符和破折号组成.字符串由 n 个破折号分成 n + 1 组
     * @param k 一个整数 k
     * @return 返回 重新格式化的许可密钥
     */
    @Override
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder ans = new StringBuilder();
        int index = s.length() - 1;
        int count = 0;
        while (index >= 0) {
            char ch = s.charAt(index--);
            if (ch != '-') {
                ans.append(Character.toUpperCase(ch));
                count++;
                if (count % k == 0) {
                    ans.append('-');
                }
            }
        }
        int length = ans.length();
        if (length > 0 && ans.charAt(length - 1) == '-') {
            ans.delete(length - 1, length);
        }
        return ans.reverse().toString();
    }
}
