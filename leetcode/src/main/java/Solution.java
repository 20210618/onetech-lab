import utils.CommonUtils;
import utils.Node;
import utils.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.stream.Collectors;

/**
 * Solution
 *
 * @author 13920
 * @since 2022/3/12
 */
class Solution {
    /**
     * 10. 正则表达式匹配
     *
     * @param s 目标字符串
     * @param p 匹配模式
     * @return 匹配结果
     */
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
     * 45. 跳跃游戏 II
     *
     * @param nums An integer array nums
     * @return The least time of jump
     */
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

    /**
     * 101. 对称二叉树 easy
     *
     * @param root 入参
     * @return 是否为对称二叉树
     */
    public boolean isSymmetric(TreeNode root) {
        LinkedList<TreeNode> aid = new LinkedList<>();
        TreeNode x = root, y = root;
        aid.offer(x);
        aid.offer(y);
        while (!aid.isEmpty()) {
            x = aid.poll();
            y = aid.poll();
            if (x == null && y == null) {
                continue;
            }
            boolean orIsNull = x == null || y == null;
            if (orIsNull || (x.val != y.val)) {
                return false;
            }
            aid.offer(x.left);
            aid.offer(y.right);
            aid.offer(x.right);
            aid.offer(y.left);
        }
        return true;
    }

    /**
     * 102. 二叉树的层序遍历
     *
     * @param root 根节点
     * @return 其节点值的层序遍历
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> aid = new LinkedList<>();
        aid.offer(root);
        while (!aid.isEmpty()) {
            List<Integer> column = new ArrayList<>();
            int size = aid.size();
            TreeNode tmp;
            for (int i = 0; i < size; i++) {
                tmp = aid.poll();
                if (tmp == null) {
                    return new ArrayList<>();
                }
                if (tmp.left != null) {
                    aid.offer(tmp.left);
                }
                if (tmp.right != null) {
                    aid.offer(tmp.right);
                }
                column.add(tmp.val);
            }
            ans.add(column);
        }
        return ans;
    }

    /**
     * 108. 将有序数组转换为二叉搜索树
     *
     * @param nums Given an integer array nums where the elements are sorted in ascending order
     * @return A height-balanced binary search tree
     */
    public TreeNode sortedArrayToBst(int[] nums) {
        return CommonUtils.arrayToBstDfs(nums, 0, nums.length - 1);
    }

    /**
     * 111. 二叉树的最小深度 easy
     *
     * @param root 入参
     * @return 最小深度
     */
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        int minValue = Integer.MAX_VALUE;
        if (root.left != null) {
            minValue = Math.min(minValue, minDepth(root.left));
        }
        if (root.right != null) {
            minValue = Math.min(minValue, minDepth(root.right));
        }
        return minValue + 1;
    }

    /**
     * 112. 路径总和
     *
     * @param root      入参根节点
     * @param targetSum 总和
     * @return 是否存在
     */
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null) {
            return root.val == targetSum;
        }
        int sum = targetSum - root.val;
        return hasPathSum(root.left, sum) || hasPathSum(root.right, sum);
    }

    /**
     * 135. 分发糖果
     *
     * @param ratings A rating value given in the integer array
     * @return The minimum number of candies you need to have to distribute the candies to the children
     */
    public int candy(int[] ratings) {
        int sum = 1;
        int current = 1;
        int increasing = 1;
        int decreasing = 0;
        int length = ratings.length;
        for (int i = 1; i < length; i++) {
            if (ratings[i] >= ratings[i - 1]) {
                current = ratings[i] == ratings[i - 1] ? 1 : current + 1;
                decreasing = 0;
                increasing = current;
                sum += current;
            } else {
                current = 1;
                decreasing++;
                if (decreasing == increasing) {
                    decreasing++;
                }
                sum += decreasing;
            }
        }
        return sum;
    }

    /**
     * 137. 只出现一次的数字
     * { @snippet :
     * int a = 0;
     * int b = 0;
     * for (int num : nums) {
     * b = ~a & (b ^ num);
     * a = ~b & (a ^ num);
     * }
     * return b;
     * }
     *
     * @param nums Given a non-empty array of integer <strong><i>nums</i></strong>
     * @return The single element
     */
    public int singleNumber(int[] nums) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            int x = 0;
            for (int num : nums) {
                x += ((num >> i) & 1);
            }
            if (x % 3 == 1) {
                ans |= (1 << i);
            }
        }
        return ans;
    }

    /**
     * 144. 二叉树的前序遍历
     * 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
     *
     * @param root The root of a binary tree
     * @return The preorder traversal of its nodes' values
     */
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while (root != null) {
            if (root.left != null) {
                TreeNode predecessor = root.left;
                while (predecessor.right != null && predecessor.right != root) {
                    predecessor = predecessor.right;
                }
                if (predecessor.right == null) {
                    predecessor.right = root;
                    ans.add(root.val);
                    root = root.left;
                } else {
                    predecessor.right = null;
                    root = root.right;
                }
            } else {
                ans.add(root.val);
                root = root.right;
            }
        }
        return ans;
    }

    /**
     * 145. 二叉树的后序遍历
     * 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
     * { @snippet :
     * // 栈stack
     * List<Integer> ans = new ArrayList<>();
     * if (root == null) {
     * return ans;
     * }
     * Stack<TreeNode> stack = new Stack<>();
     * TreeNode predecessor = null;
     * while (root != null || !stack.isEmpty()) {
     * while (root != null) {
     * stack.add(root);
     * root = root.left;
     * }
     * root = stack.pop();
     * if (root.right == null || root.right == predecessor) {
     * ans.add(root.val);
     * predecessor = root;
     * root = null;
     * } else {
     * stack.add(root);
     * root = root.right;
     * }
     * }
     * return ans;
     * }
     *
     * @param root The root of a binary tree
     * @return the postorder traversal of its nodes' values
     */
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode predecessor = null;
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.add(root);
                root = root.left;
            }
            root = stack.pop();
            if (root.right == null || root.right == predecessor) {
                ans.add(root.val);
                predecessor = root;
                root = null;
            } else {
                stack.add(root);
                root = root.right;
            }
        }
        return ans;
    }

    /**
     * 169. 多数元素
     *
     * @param nums Given an array of size n
     * @return The majority element
     */
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int result = 0;
        for (int num : nums) {
            if (cnt == 0) {
                result = num;
            }
            cnt += result == num ? 1 : -1;
        }
        return result;
    }

    /**
     * 172. 阶乘后的零
     *
     * @param n n!的 n 值
     * @return 结果中尾随零的数量
     */
    public int trailingZeroes(int n) {
        int sum = 0;
        for (int i = 5; i <= n; i += 5) {
            for (int j = i; j % 5 == 0; j /= 5) {
                sum++;
            }
        }
        return sum;
    }

    /**
     * 187. 重复的DNA序列
     *
     * @param s a series of DNA
     * @return subsequences of the string of 's'
     */
    public List<String> findRepeatedDnaSequences(String s) {
        int left = 0;
        final int right = 10;
        int length = s.length();
        List<String> ans = new ArrayList<>();
        Map<String, Integer> record = new HashMap<>(100000);
        while (left + right <= length) {
            String tmp = s.substring(left, left + right);
            record.put(tmp, record.getOrDefault(tmp, 0) + 1);
            left++;
            if (record.get(tmp) == 2) {
                ans.add(tmp);
            }
        }
        return ans;
    }

    /**
     * 191. 位1的个数
     *
     * @param n An unsigned integer
     * @return The number of '1' bit
     */
    public int hammingWeight(int n) {
        int sum = 0;
        while (n != 0) {
            n &= (n - 1);
            sum++;
        }
        return sum;
    }

    /**
     * 201. 数字范围按位与
     *
     * @param left  An integer
     * @param right An integer
     * @return The bitwise AND of all numbers in this range, inclusive.
     */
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
     * 204. 计数质数
     *
     * @param n Given a integer
     * @return The number of non-negative prime number less than n
     */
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
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (1 << 30) % n == 0;
    }

    /**
     * 268. 丢失的数字
     *
     * @param nums Given an array nums containing n distinct numbers in the range [0, n]
     * @return return the only number in the range that is missing from the array.
     */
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
     * 462. 最少移动次数使数组元素相等 II
     *
     * @param nums Given an integer array nums of size n
     * @return return the minimum number of moves required to make all array elements equal.
     */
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
     * 532. 数组中的 k-diff 数对
     *
     * @param nums nums
     * @param k    k
     * @return return the number of unique k-diff pairs in the array.
     */
    public int findPairs(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int val : nums) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        int ans = 0;
        for (int key : map.keySet()) {
            if (k == 0) {
                if (map.get(key) > 1) {
                    ans++;
                }
            } else {
                int left = key - k;
                int right = key + k;
                if (map.getOrDefault(left, 0) > 0) {
                    ans++;
                }
                if (map.getOrDefault(right, 0) > 0) {
                    ans++;
                }
            }
            map.put(key, 0);
        }
        return ans;
    }

    /**
     * 605. 种花问题
     *
     * @param flowerbed flowerbed
     * @param n         n
     * @return return if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule.
     */
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int length = flowerbed.length;
        for (int i = 0; i < length; i++) {
            boolean left = i - 1 < 0 || flowerbed[i - 1] == 0;
            boolean right = i + 1 == length || flowerbed[i + 1] == 0;
            if (flowerbed[i] == 0 && left && right) {
                n--;
                flowerbed[i] = 1;
            }
        }
        return n <= 0;
    }

    /**
     * 658. 找到 K 个最接近的元素
     *
     * @param arr arr
     * @param k   k
     * @param x   x
     * @return return the k the closest integers to x in the array.
     */
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        // TODO
        List<Integer> ans = Arrays.stream(arr).boxed().sorted(((o1, o2) -> o1.intValue() == o2.intValue() ? 0 : Math.abs(o1 - x) - Math.abs(o2 - x))).collect(Collectors.toList());
        ans = ans.subList(0, k);
        Collections.sort(ans);
        return ans;
    }

    /**
     * 661. 图片平滑器 easy
     *
     * @param img 图片二维数组的表示方式
     * @return 平滑结果
     */
    public int[][] imageSmoother(int[][] img) {
        int m = img.length, n = img[0].length;
        int[][] ret = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int num = 0, sum = 0;
                for (int x = i - 1; x < i + 2; x++) {
                    for (int y = j - 1; y < j + 2; y++) {
                        if (x >= 0 && x < m && y >= 0 && y < n) {
                            num++;
                            sum += img[x][y];
                        }
                    }
                }
                ret[i][j] = sum / num;
            }
        }
        return ret;
    }

    /**
     * 680. 验证回文字符串 Ⅱ
     *
     * @param s s
     * @return return true if the s can be palindrome after deleting at most one character from it.
     */
    public boolean validPalindrome(String s) {
        int cnt = 0;
        int start = 0;
        int end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start++) != s.charAt(end--)) {
                cnt++;
            }
            if (cnt > 1) {
                return false;
            }
        }
        return true;
    }

    /**
     * 682. 棒球比赛
     *
     * @param ops The list of operations recorded
     * @return The sum of score
     */
    public int calPoints(String[] ops) {
        int sum = 0;
        List<Integer> scores = new ArrayList<>();
        for (String op : ops) {
            int length = scores.size();
            switch (op.charAt(0)) {
                case '+' -> {
                    sum += scores.get(length - 1) + scores.get(length - 2);
                    scores.add(scores.get(length - 1) + scores.get(length - 2));
                }
                case 'D' -> {
                    sum += scores.get(length - 1) * 2;
                    scores.add(scores.get(length - 1) * 2);
                }
                case 'C' -> {
                    sum -= scores.get(length - 1);
                    scores.remove(length - 1);
                }
                default -> {
                    sum += Integer.parseInt(op);
                    scores.add(Integer.parseInt(op));
                }
            }
        }
        return sum;
    }

    /**
     * 693. 交替位二进制数
     *
     * @param n a positive integer given
     * @return true or false
     */
    public boolean hasAlternatingBits(int n) {
        long sum = n % 2 == 0 ? 0 : 1;
        while (sum < n) {
            //这里注意 ？ 的优先级低于 +
            sum = sum * 4 + (sum % 2 == 0 ? 2 : 1);
        }
        return sum == n;
    }

    /**
     * 699. 掉落的方块
     *
     * @param positions Given a 2D integer array positions
     * @return Return an integer array answer where ans[i] represents the height described above after dropping the ith
     * square.
     */
    public List<Integer> fallingSquares(int[][] positions) {
        int length = positions.length;
        List<Integer> heights = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            int left = positions[i][0];
            int right = positions[i][1] + left;
            int height = positions[i][1];
            for (int j = 0; j < i; j++) {
                int visitedLeft = positions[j][0];
                int visitedRight = visitedLeft + positions[j][1];
                if (visitedLeft < right && visitedRight > left) {
                    height = Math.max(height, heights.get(j) + positions[i][1]);
                }
            }
            heights.add(height);
        }
        for (int i = 1; i < length; i++) {
            heights.set(i, Math.max(heights.get(i - 1), heights.get(i)));
        }
        return heights;
    }

    /**
     * 719. 找出第 K 小的数对距离
     *
     * @param nums nums
     * @param k    k
     * @return return the kth smallest distance among all the pairs nums[i] and nums[j] where 0 <= i < j < nums.length.
     */
    public int smallestDistancePair(int[] nums, int k) {
        // TODO
        return -1;
    }

    /**
     * 728. 自除数
     *
     * @param left  start number
     * @param right end number
     * @return All self divisor
     */
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> answer = new ArrayList<>();
        for (int i = left; i < 1 + right; i++) {
            boolean isFlag = true;
            int temp = i;
            while (temp > 0) {
                int digit = temp % 10;
                if (digit == 0 || i % digit != 0) {
                    isFlag = false;
                    break;
                }
                temp /= 10;
            }
            if (isFlag) {
                answer.add(i);
            }
        }
        return answer;
    }

    /**
     * 744. 寻找比目标字母大的最小字母
     * { @snippet :
     * // 方法一：
     * int ch = (target - 'a' + 1) % 26;
     * for (char key : letters) {
     * if (key - 'a' >= ch) {
     * return key;
     * }
     * }
     * return letters[0];
     * }
     *
     * @param letters A sorted list of character
     * @param target  a target character
     * @return The smallest character in the array that is larger than target
     */
    public char nextGreatestLetter(char[] letters, char target) {
        int length = letters.length;
        if (target >= letters[length - 1]) {
            return letters[0];
        }
        int low = 0;
        int high = length - 1;
        while (low < high) {
            int mid = (high - low) / 2 + low;
            if (target < letters[mid]) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return letters[low];
    }

    /**
     * 762. 二进制表示中质数个计算置位
     *
     * @param left  One integer
     * @param right One integer
     * @return return the count of numbers having a prime number of set bits
     */
    public int countPrimeSetBits(int left, int right) {
        int sum = 0;
        int primeNumber = 0b10100010100010101100;
        for (int i = left; i < right + 1; i++) {
            if (((1 << Integer.bitCount(i)) & primeNumber) != 0) {
                sum++;
            }
        }
        return sum;
    }

    /**
     * 796. 旋转字符串
     *
     * @param s    The String s
     * @param goal The String goal
     * @return if and only if s can become goal after some number of shifts on s.
     */
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    /**
     * 804. 唯一摩尔斯密码词
     *
     * @param words Given an array of strings
     * @return The number of different transformations among all words we have
     */
    public int uniqueMorseRepresentations(String[] words) {
        String[] MORSE = {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
                ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...",
                "-", "..-", "...-", ".--", "-..-", "-.--", "--.."};
        Set<String> transformations = new HashSet<>();
        for (String word : words) {
            StringBuilder code = new StringBuilder();
            for (char c : word.toCharArray()) {
                code.append(MORSE[c - 'a']);
            }
            transformations.add(code.toString());
        }
        return transformations.size();
    }

    /**
     * 812. 最大三角形面积
     *
     * @param points Given an array of points on the X-Y plane points
     * @return return the area of the largest triangle that can be formed by any three different points
     */
    public double largestTriangleArea(int[][] points) {
        int ans = 0;
        int length = points.length;
        for (int i = 0; i < length; i++) {
            for (int j = i + 1; j < length; j++) {
                for (int k = j + 1; k < length; k++) {
                    int value = points[i][0] * points[j][1] +
                            points[j][0] * points[k][1] +
                            points[k][0] * points[i][1] -
                            points[i][0] * points[k][1] -
                            points[j][0] * points[i][1] -
                            points[k][0] * points[j][1];
                    ans = Math.max(ans, Math.abs(value));
                }
            }
        }
        return ans * 0.5;
    }

    /**
     * 875. 爱吃香蕉的珂珂
     *
     * @param piles piles
     * @param h     hours
     * @return Return the minimum integer k such that she can eat all the bananas within h hours.
     */
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile : piles) {
            if (right < pile) {
                right = pile;
            }
        }
        int ans = right;
        while (left < right) {
            int speed = (right - left) / 2 + left;
            long needTime = CommonUtils.getNeedTime(piles, speed);
            if (needTime <= h) {
                ans = speed;
                right = speed;
            } else {
                left = speed + 1;
            }
        }
        return ans;
    }

    /**
     * 890. 查找和替换模式
     *
     * @param words   words
     * @param pattern pattern
     * @return return a list of words[i] that match pattern.
     */
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> list = new ArrayList<>();
        for (String word : words) {
            int length = word.length();
            Set<Character> exist = new HashSet<>();
            Map<Character, Character> mapping = new HashMap<>(length);
            for (int i = 0; i < length; i++) {
                char val = word.charAt(i);
                char key = pattern.charAt(i);
                if (mapping.containsKey(key) && mapping.get(key) != val) {
                    break;
                }
                if (!mapping.containsKey(key) && exist.contains(val)) {
                    break;
                }
                exist.add(val);
                mapping.put(key, val);
                if (i == length - 1) {
                    list.add(word);
                }
            }
        }
        return list;
    }

    /**
     * 929. 独特的电子邮件地址
     *
     * @param emails emails
     * @return return the number of different addresses that actually receive mails.
     */
    public int numUniqueEmails(String[] emails) {
        Set<String> set = new HashSet<>();
        for (String email : emails) {
            int spilt = email.indexOf('@');
            String localName = email.substring(0, spilt).split("\\+")[0];
            localName = localName.replace(".", "");
            set.add(localName + email.substring(spilt));
        }
        return set.size();
    }

    /**
     * 953. 验证外星语词典
     *
     * @param words Given a sequence of words written in the alien language
     * @param order the order of the alphabet
     * @return return true if and only if the given words are sorted lexicographically in this alien language
     */
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character, Integer> map = new HashMap<>(26);
        int index = 0;
        for (char value : order.toCharArray()) {
            map.put(value, index);
            index++;
        }
        int length = words.length;
        for (int i = 1; i < length; i++) {
            index = 0;
            while (index < words[i - 1].length() && index < words[i].length()) {
                char first = words[i - 1].charAt(index);
                char second = words[i].charAt(index);
                if (map.get(first) > map.get(second)) {
                    return false;
                }
                if (map.get(first) < map.get(second)) {
                    break;
                }
                index++;
            }
            if (index == words[i].length() && words[i - 1].length() > words[i].length()) {
                return false;
            }
        }
        return true;
    }

    /**
     * 961. 在长度 2N 的数组中找出重复 N 次的元素
     *
     * @param nums nums
     * @return Return the element that is repeated n times.
     */
    public int repeatedNTimes(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }

    /**
     * 965. 单值二叉树
     *
     * @param root Given the root of a binary tree
     * @return return true if the given tree is uni-valued, or false otherwise.
     */
    public boolean isUnivalTree(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        int value = root.val;
        stack.add(root);
        while (!stack.isEmpty()) {
            if (root.left != null) {
                stack.add(root.left);
            }
            if (root.right != null) {
                stack.add(root.right);
            }
            root = stack.pop();
            if (root.val != value) {
                return false;
            }
        }
        return true;
    }

    /**
     * 1021. 删除最外层的括号
     *
     * @param s String s
     * @return Return s after removing the outermost parentheses of every primitive string in the primitive decomposition of s.
     */
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
                if (stack.size() > 1) {
                    ans.append(ch);
                }
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    ans.append(ch);
                }
            }
        }
        return ans.toString();
    }

    /**
     * 1037. 有效的回旋镖
     *
     * @param points points
     * @return return true if these points are a boomerang.
     */
    public boolean isBoomerang(int[][] points) {
        int[] x = {points[0][0] - points[1][0], points[0][1] - points[1][1]};
        int[] y = {points[0][0] - points[2][0], points[0][1] - points[2][1]};
        return x[0] * y[1] - x[1] * y[0] != 0;
    }

    /**
     * 1051. 高度检查器
     *
     * @param heights heights
     * @return Return the number of indices where heights[i] != expected[i].
     */
    public int heightChecker(int[] heights) {
        int length = Arrays.stream(heights).max().isPresent() ? Arrays.stream(heights).max().getAsInt() : 0;
        int[] bucket = new int[length];
        for (int val : heights) {
            bucket[val - 1]++;
        }
        int cnt = 0;
        int index = 0;
        for (int i = 0; i < length; i++) {
            while (bucket[i]-- > 0) {
                if (heights[index++] != i + 1) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    /**
     * 1305. 两棵二叉搜索树中的所有元素
     *
     * @param root1 The binary sorted tree
     * @param root2 The binary sorted tree
     * @return A list containing all the integers from both trees sorted in ascending order
     */
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> ans = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        if (root1 != null) {
            queue.add(root1);
        }
        if (root2 != null) {
            queue.add(root2);
        }
        while (!queue.isEmpty()) {
            TreeNode tmp = queue.poll();
            ans.add(tmp.val);
            if (tmp.left != null) {
                queue.add(tmp.left);
            }
            if (tmp.right != null) {
                queue.add(tmp.right);
            }
        }
        ans.sort(Comparator.comparingInt(o -> o));
        return ans;
    }

    /**
     * 1662. 检查两个字符串数组是否相等
     *
     * @param word1 给你两个字符串数组 word1
     * @param word2 给你两个字符串数组 word2
     * @return 返回两个数组表示的字符串是否相同
     */
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder one = new StringBuilder();
        for (String word : word1) {
            one.append(word);
        }
        StringBuilder two = new StringBuilder();
        for (String word : word2) {
            two.append(word);
        }
        return one.toString().equals(two.toString());
    }

    /**
     * 1672. 最富有客户的资产总量
     *
     * @param accounts Given an m x n integer grid accounts
     * @return The wealth that the richest customer has
     */
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for (int[] wealth : accounts) {
            int sum = 0;
            for (int value : wealth) {
                sum += value;
            }
            if (max < sum) {
                max = sum;
            }
        }
        return max;
    }

    /**
     * 1773. 统计匹配检索规则的物品数量
     *
     * @param items     items[i] = [type_i, color_i, name_i] ，描述第 i 件物品的类型、颜色以及名称。
     * @param ruleKey   ruleKey 和 ruleValue 表示的检索规则。
     * @param ruleValue ruleKey 和 ruleValue 表示的检索规则。
     * @return 匹配检索规则的物品数量
     */
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int column = ruleKey.equals("type") ? 0 : ruleKey.equals("name") ? 2 : 1;
        int ans = 0;
        for (List<String> item : items) {
            ans += item.get(column).equals(ruleValue) ? 1 : 0;
        }
        return ans;
    }

    /**
     * 1823. 找出游戏的获胜者
     *
     * @param n The number of partners
     * @param k Count the next k friends in the clockwise direction
     * @return The winner of the game
     */
    public int findTheWinner(int n, int k) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        int size = n;
        int current = 0;
        while (size > 0 && size != 1) {
            current = (current + k - 1) % size;
            list.remove(current);
            size--;
        }
        return list.get(0) + 1;
    }

    /**
     * 2024. 考试的最大困扰度
     *
     * @param answerKey String of answers
     * @param k         the time of operation
     * @return the number of a series of 'T' or 'F'
     */
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int ans = 0;
        int length = answerKey.length();
        for (int left = 0, right = 0, sum = 0; right < length; right++) {
            sum += answerKey.charAt(right) == 'T' ? 0 : 1;
            while (sum > k) {
                sum -= answerKey.charAt(left++) == 'T' ? 0 : 1;
            }
            ans = Math.max(ans, right - left + 1);
        }
        for (int left = 0, right = 0, sum = 0; right < length; right++) {
            sum += answerKey.charAt(right) == 'F' ? 0 : 1;
            while (sum > k) {
                sum -= answerKey.charAt(left++) == 'T' ? 0 : 1;
            }
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }

    /**
     * 2027. 转换字符串的最少操作次数
     *
     * @param s s
     * @return Return the minimum number of moves required so that all the characters of s are converted to 'O'.
     */
    public int minimumMoves(String s) {
        final char x = 'X';
        int length = s.length();
        int cnt = 0;
        for (int i = 0; i < length; i++) {
            char ch = s.charAt(i);
            if (ch == x) {
                i += 2;
                cnt++;
            }
        }
        return cnt;
    }

    /**
     * 2028. 找出缺失的观测数据
     *
     * @param rolls 剩余 m 次投掷的数据
     * @param mean  n + m 次投掷数据的平均值
     * @param n     缺失的数量
     * @return 缺失的观测数据
     */
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int sum = 0;
        int minis, average, num;
        int m = rolls.length;
        int[] ans = new int[n];
        for (int roll : rolls) {
            sum += roll;
        }
        minis = (n + m) * mean - sum;
        if (minis < n || minis > n * 6) {
            return new int[]{};
        }
        average = minis / n;
        num = minis % n;
        for (int i = 0; i < n; i++) {
            ans[i] = average;
            if (i < num) {
                ans[i] += 1;
            }
        }
        return ans;
    }

    /**
     * 2160. 拆分数位后四位数字的最小和
     *
     * @param num num
     * @return Return the minimum possible sum of new1 and new2.
     */
    public int minimumSum(int num) {
        int[] array = new int[4];
        int index = 0;
        for (char val : Integer.toString(num).toCharArray()) {
            array[index++] = val - '0';
        }
        Arrays.sort(array);
        return (array[0] + array[1]) * 10 + array[2] + array[3];
    }

    /**
     * 2161. 根据给定数字划分数组
     *
     * @param nums  An integer array nums that the index start from 0
     * @param pivot The integer
     * @return Result array after rearrangement of the nums array
     */
    public int[] pivotArray(int[] nums, int pivot) {
        int length = nums.length;
        int[] ans = new int[length];
        int index = 0;
        for (int num : nums) {
            if (num < pivot) {
                ans[index] = num;
                index++;
            }
        }
        for (int num : nums) {
            if (num == pivot) {
                ans[index] = num;
                index++;
            }
        }
        for (int num : nums) {
            if (num > pivot) {
                ans[index] = num;
                index++;
            }
        }
        return ans;
    }

    /**
     * 2206. 将数组划分成相等数对
     *
     * @param nums nums
     * @return Return true if nums can be divided into n pairs, otherwise return false.
     */
    public boolean divideArray(int[] nums) {
        int length = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < length; i += 2) {
            if ((nums[i] ^ nums[i + 1]) != 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 2210. 统计数组中峰和谷的数量
     *
     * @param nums nums
     * @return Return the number of hills and valleys in nums.
     */
    public int countHillValley(int[] nums) {
        int cnt = 0;
        int length = nums.length;
        for (int i = 1; i < length - 1; i++) {
            int left = i - 1;
            while (nums[left] == nums[i]) {
                if (left - 1 < 0) {
                    break;
                }
                left--;
            }
            int right = i + 1;
            while (nums[right] == nums[i]) {
                i++;
                if (right + 2 > length) {
                    break;
                }
                right++;
            }
            left = nums[i] - nums[left];
            right = nums[right] - nums[i];
            boolean isValid = left > 0 && right < 0 || left < 0 && right > 0;
            if (isValid) {
                cnt++;
            }
        }
        return cnt;
    }

}
