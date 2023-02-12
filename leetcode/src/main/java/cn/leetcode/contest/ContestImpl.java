/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.contest;

import cn.leetcode.utils.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * contest.ContestImpl
 *
 * @author xinyuxinyuan
 * @since 2022/11/6 11:25
 */
public class ContestImpl implements Contest {
    /**
     * 2461. 长度为 K 子数组中的最大和
     *
     * @param nums 给你一个整数数组 nums
     * @param k    给你一个整数 k
     * @return 返回满足题面要求的最大子数组和。如果不存在子数组满足这些条件，返回 0
     */
    @Override
    public long maximumSubarraySum(int[] nums, int k) {
        long max = 0;
        int length = nums.length;
        for (int i = 0; i < length + 1 - k; i++) {
            long sum = 0;
            Set<Integer> distinct = new HashSet<>();
            for (int j = 0; j < k; j++) {
                int val = nums[i + j];
                if (distinct.contains(val)) {
                    sum = 0;
                    break;
                }
                distinct.add(val);
                sum += val;
            }
            max = Math.max(max, sum);
        }
        return max;
    }

    /**
     * 6229. 对数组执行操作
     *
     * @param nums 一个下标从 0 开始的数组 nums，数组大小为 n，且由非负整数组成
     * @return 返回结果数组
     */
    @Override
    public int[] applyOperations(int[] nums) {
        int length = nums.length;
        for (int i = 0; i < length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                nums[i + 1] = 0;
                nums[i] = nums[i] * 2;
            }
        }
        int zero = 0;
        for (int i = 0; i < length; i++) {
            while (nums[zero] != 0) {
                zero++;
            }
            if (zero > i) {
                i = zero;
            } else if (nums[i] != 0 && zero < i) {
                nums[zero++] = nums[i];
                nums[i] = 0;
            }
        }
        return nums;
    }

    /**
     * 6233. 温度转换 显示英文描述
     *
     * @param celsius 给你一个四舍五入到两位小数的非负浮点数 celsius 来表示温度
     * @return 你需要将摄氏度转换为 开氏度（Kelvin）和 华氏度（Fahrenheit），
     * 并以数组 ans = [kelvin, fahrenheit] 的形式返回结果。
     */
    @Override
    public double[] convertTemperature(double celsius) {
        return new double[]{celsius + 273.15, celsius * 1.80 + 32.00};
    }

    /**
     * 6237. 不同的平均值数目
     *
     * @param nums 给你一个下标从 0 开始长度为 偶数 的整数数组 nums
     * @return 返回能得到的不同平均值的数目
     */
    @Override
    public int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> distinct = new HashSet<>();
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            distinct.add(nums[left++] + nums[right--]);
        }
        return distinct.size();
    }

    /**
     * 6241. 数组中不等三元组的数目
     *
     * @param nums 给你一个下标从 0 开始的正整数数组 nums
     * @return 返回满足条件三元组的数目
     */
    @Override
    public int unequalTriplets(int[] nums) {
        int ans = 0;
        Arrays.sort(nums);
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            int a = nums[i];
            for (int j = i + 1; j < length; j++) {
                int b = nums[j];
                for (int k = j + 1; k < length; k++) {
                    int c = nums[k];
                    boolean diff = a != b && a != c && b != c;
                    if (diff) {
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    /**
     * 6242. 二叉搜索树最近节点查询
     *
     * @param root    给你一个二叉搜索树的根节点 root
     * @param queries 给你一个由正整数组成、长度为 n 的数组 queries
     * @return 返回一个长度为 n 的 二维 答案数组 answer ，其中 answer[i] = [mini, maxi]
     */
    @Override
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<List<Integer>> ans = new ArrayList<>();
        for (Integer query : queries) {
            TreeNode node = root;
            int mini = -1;
            int maxi = Integer.MAX_VALUE;
            while (node != null) {
                int val = node.val;
                if (val < query) {
                    mini = Math.max(mini, val);
                    node = node.right;
                } else if (val > query) {
                    maxi = Math.min(maxi, val);
                    node = node.left;
                } else {
                    maxi = mini = query;
                    break;
                }
            }
            List<Integer> list = new ArrayList<>();
            list.add(mini);
            list.add(maxi != Integer.MAX_VALUE ? maxi : -1);
            ans.add(list);
        }
        return ans;
    }

    /**
     * 6245. 找出中枢整数
     *
     * @param n 给你一个正整数 n
     * @return 返回满足下述条件的中枢整数 x
     */
    @Override
    public int pivotInteger(int n) {
        for (int i = 0; i < n; i++) {
            if (((i + 1) + 1) * (i + 1) == (n + (i + 1)) * (n - i)) {
                return i + 1;
            }
        }
        return -1;
    }

    /**
     * 6246. 追加字符以获得子序列
     *
     * @param s 给你两个仅由小写英文字母组成的字符串 s 和 t
     * @param t 给你两个仅由小写英文字母组成的字符串 s 和 t
     * @return 返回需要追加的最少字符数
     */
    @Override
    public int appendCharacters(String s, String t) {
        int index = 0;
        int length = t.length();
        for (char c : s.toCharArray()) {
            if (index < length && c == t.charAt(index)) {
                index++;
            }
        }
        return length - index;
    }

    /**
     * 6249. 分割圆的最少切割次数
     *
     * @param n 给你一个整数 n
     * @return 请你返回将圆切割成相等的 n 等分的最少切割次数
     */
    @Override
    public int numberOfCuts(int n) {
        return n == 1 || n % 2 == 0 ? n / 2 : n;
    }

    /**
     * 6250. 行和列中一和零的差值
     *
     * @param grid 给你一个下标从 0 开始的 m x n 二进制矩阵 grid
     * @return 请你返回差值矩阵 diff
     */
    @Override
    public int[][] onesMinusZeros(int[][] grid) {
        int row = grid.length;
        int column = grid[0].length;
        int[] rowValue = new int[row];
        int[] columnValue = new int[column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                int val = grid[i][j] == 1 ? 1 : -1;
                rowValue[i] += val;
                columnValue[j] += val;
            }
        }
        int[][] ans = new int[row][column];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                ans[i][j] += rowValue[i] + columnValue[j];
            }
        }
        return ans;
    }

    /**
     * 6253. 回环句
     *
     * @param sentence 给你一个字符串 sentence
     * @return 判断它是不是一个回环句。如果是，返回 true ；否则，返回 false
     */
    @Override
    public boolean isCircularSentence(String sentence) {
        char last = 'A';
        int length = sentence.length();
        for (int i = 0; i < length; i++) {
            char c = sentence.charAt(i++);
            while (i < length && c != ' ') {
                last = c;
                c = sentence.charAt(i++);
            }
            if (i < length) {
                if (sentence.charAt(i) != last) {
                    return false;
                }
            }
        }
        return sentence.charAt(0) == sentence.charAt(length - 1);
    }

    /**
     * 6254. 划分技能点相等的团队
     *
     * @param skill 给你一个正整数数组 skill ，数组长度为偶数 n
     * @return 返回所有团队的化学反应之和，如果无法使每个团队的技能点之和相等，则返回 -1
     */
    @Override
    public long dividePlayers(int[] skill) {
        long ans = 0L;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : skill) {
            ans += i;
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int length = skill.length / 2;
        int ave = (int) (ans % length);
        if (ave != 0) {
            return -1;
        }
        ave = (int) (ans / length);
        ans = 0L;
        for (int i = 0; i < length; i++) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 0) {
                    continue;
                }
                Integer key = entry.getKey();
                int abs = Math.abs(ave - key);
                if (!map.containsKey(abs) || map.getOrDefault(abs, 0) == 0) {
                    return -1;
                }
                ans += (long) abs * key;
                map.put(key, map.get(key) - 1);
                map.put(abs, map.get(abs) - 1);
            }
        }
        return ans;
    }

    /**
     * 6257. 删除每行中的最大值
     *
     * @param grid 一个 m x n 大小的矩阵 grid
     * @return 从每一行删除值最大的元素, 将删除元素中的最大值与答案相加. 返回执行上述操作后的答案
     */
    @Override
    public int deleteGreatestValue(int[][] grid) {
        int length = grid[0].length;
        int[] maxS = new int[length];
        for (int[] ints : grid) {
            Arrays.sort(ints);
            for (int i = 0; i < length; i++) {
                maxS[i] = Math.max(maxS[i], ints[i]);
            }
        }
        return Arrays.stream(maxS).sum();
    }

    /**
     * 6258. 数组中最长的方波
     *
     * @param nums 一个整数数组 nums
     * @return 返回 nums 中 最长方波 的长度
     */
    @Override
    public int longestSquareStreak(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = -1;
        int length = nums.length;
        for (int i = 0; i < length - 1; i++) {
            int cnt = 1;
            int val = nums[i];
            while (!set.isEmpty() && set.contains(val * val)) {
                set.remove(val * val);
                val *= val;
                cnt++;
            }
            if (cnt == 1) {
                cnt = -1;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    /**
     * 6261. 数组中字符串的最大值
     *
     * @param strs 一个字符串数组 strs
     * @return 返回 strs 中字符串的 最大值
     */
    @Override
    public int maximumValue(String[] strs) {
        int ans = 0;
        for (String str : strs) {
            int sum = 0;
            for (char c : str.toCharArray()) {
                if (Character.isDigit(c)) {
                    sum = sum * 10 + c - '0';
                } else {
                    sum = str.length();
                    break;
                }
            }
            ans = Math.max(ans, sum);
        }
        return ans;
    }

    /**
     * 6269. 到目标字符串的最短距离
     *
     * @param words      给一个下标从 0 开始的环形字符串数组 words
     * @param target     一个字符串 target
     * @param startIndex 从 startIndex 开始，你一次可以用 1 步移动到下一个或者前一个单词
     * @return 返回到达目标字符串 target 所需的最短距离。如果 words 中不存在字符串 target ，返回 -1
     */
    @Override
    public int closetTarget(String[] words, String target, int startIndex) {
        int length = words.length;
        int ans = length;
        for (int i = 0; i < length; i++) {
            if (words[i].equals(target)) {
                ans = Math.min(ans, Math.min(Math.abs(i - startIndex), length - Math.abs(i - startIndex)));
            }
        }
        return ans == length ? -1 : ans;
    }

    /**
     * 6273. 最多可以摧毁的敌人城堡数目
     *
     * @param forts 一个长度为 n，下标从 0 开始的整数数组 forts
     * @return 返回最多可以摧毁的敌人城堡数目
     */
    @Override
    public int captureForts(int[] forts) {
        int ans = 0;
        int length = forts.length;
        for (int i = 0; i < length; i++) {
            int start = i;
            if (forts[start] == -1 || forts[start] == 1) {
                i++;
                while (i < length && forts[i] == 0) {
                    i++;
                }
                if (i < length && Math.abs(forts[i] - forts[start]) == 2) {
                    ans = Math.max(ans, i - start - 1);
                }
                i--;
            }
        }
        return ans;
    }

    /**
     * 6281. 正整数和负整数的最大计数
     *
     * @param nums 一个按非递减顺序排列的数组 nums
     * @return 返回正整数数目和负整数数目中的最大值
     */
    @Override
    public int maximumCount(int[] nums) {
        int neg = 0;
        int zero = 0;
        for (int num : nums) {
            if (num < 0) {
                neg++;
            } else if (num == 0) {
                zero++;
            }
        }
        return Math.max(nums.length - neg - zero, neg);
    }

    /**
     * 6282. 执行 K 次操作后的最大分数
     *
     * @param nums 一个下标从 0 开始的整数数组 nums
     * @param k    一个整数 k
     * @return 返回在恰好执行 k 次操作后，你可能获得的最大分数
     */
    @Override
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a, b) -> b - a);
        for (int num : nums) {
            priorityQueue.add(num);
        }
        long sum = 0;
        for (int i = 0; i < k && !priorityQueue.isEmpty(); i++) {
            Integer poll = priorityQueue.poll();
            sum += poll;
            priorityQueue.add((int) Math.ceil(poll / 3.0));
        }
        return sum;
    }

    /**
     * 6285. 根据规则将箱子分类
     *
     * @param length 四个整数之一 length
     * @param width  四个整数之一 width
     * @param height 四个整数之一 height
     * @param mass   四个整数之一 mass
     * @return 返回一个表示箱子类别的字符串
     */
    @Override
    public String categorizeBox(int length, int width, int height, int mass) {
        boolean bulky = Math.max(length, Math.max(width, height)) >= 10000 || length * width * height >= Math.pow(10, 9);
        boolean heavy = mass >= 100;
        if (heavy && bulky) {
            return "Both";
        } else if (heavy) {
            return "Heavy";
        } else if (bulky) {
            return "Bulky";
        }
        return "Neither";
    }

    /**
     * 6291. 数组元素和与数字和的绝对差
     *
     * @param nums 一个正整数数组 nums
     * @return 返回元素和与数字和的绝对差
     */
    @Override
    public int differenceOfSum(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            ans += num;
            while (num > 0) {
                ans -= num % 10;
                num /= 10;
            }
        }
        return Math.abs(ans);
    }

    /**
     * 6300. 最小公共值
     *
     * @param nums1 一个整数数组 nums1
     * @param nums2 一个整数数组 nums2
     * @return 返回两个数组的最小公共整数
     */
    @Override
    public int getCommon(int[] nums1, int[] nums2) {
        int size = nums1.length;
        int length = nums2.length;
        for (int i = 0, j = 0; i < size && j < length; ) {
            int res = nums1[i] - nums2[j];
            if (res > 0) {
                j++;
            } else if (res < 0) {
                i++;
            } else {
                return nums1[i];
            }
        }
        return -1;
    }

    /**
     * 6275. 使数组中所有元素相等的最小操作数 II
     *
     * @param nums1 一个整数数组 nums1
     * @param nums2 一个整数数组 nums2
     * @param k     一个整数 k
     * @return 返回使 nums1 等于 nums2 的最少操作数。如果没办法让它们相等,请你返回 -1
     */
    @Override
    public long minOperations(int[] nums1, int[] nums2, int k) {
        long increase = 0;
        long decrease = 0;
        int length = nums1.length;
        for (int i = 0; i < length; i++) {
            int diff = nums2[i] - nums1[i];
            if (k == 0 && diff != 0 || k != 0 && Math.abs(diff) % k != 0) {
                return -1;
            }
            if (diff > 0) {
                increase += diff / k;
            }
            if (diff < 0) {
                decrease += -diff / k;
            }
        }
        return increase == decrease ? increase : -1;
    }

    /**
     * 6296. 交替数字和
     *
     * @param n 一个正整数 n
     * @return 返回所有数字及其对应符号的和
     */
    @Override
    public int alternateDigitSum(int n) {
        int sum = 0;
        int neg = 1;
        for (char ch : Integer.toString(n).toCharArray()) {
            sum += (ch - '0') * neg;
            neg *= -1;
        }
        return sum;
    }

    /**
     * 6337. 统计桌面上的不同数字
     *
     * @param n 一个正整数 n
     * @return 返回在 10^9 天之后，出现在桌面上的不同整数的数目
     */
    @Override
    public int distinctIntegers(int n) {
        return Math.max(n - 1, 1);
    }

    /**
     * 6338. 猴子碰撞的方法数
     *
     * @param n 有一个正凸多边形,其上共有 n 个顶点。顶点按顺时针方向从 0 到 n - 1 依次编号
     * @return 返回猴子至少发生一次碰撞的移动方法数。由于答案可能非常大，请返回对 10^9+7 取余后的结果
     */
    @Override
    public int monkeyMove(int n) {
        final int mod = 1000000007;
        long ans = 1;
        long x = 2;
        while (n > 0) {
            if ((n & 1) == 1) {
                ans = ans * x % mod;
            }
            x = x * x % mod;
            n >>= 1;
        }
        return (int) ((ans + mod) % mod);
    }

    @Override
    public int[] separateDigits(int[] nums) {
        List<Integer> list = new ArrayList<>();
        StringBuilder numStr = new StringBuilder();
        for (int num : nums) {
            numStr.append(num);
        }
        int length = numStr.length();
        int[] ans = new int[length];
        for (int i = 0; i < length; i++) {
            ans[i] = numStr.charAt(i) - '0';
        }
        return ans;
    }

    @Override
    public int maxCount(int[] banned, int n, int maxSum) {
        Set<Integer> set = new HashSet<>();
        for (int i : banned) {
            if (i <= maxSum) {
                set.add(i);
            }
        }
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                maxSum -= i;
                if (maxSum >= 0) {
                    ans++;
                } else {
                    break;
                }
            }
        }
        return ans;
    }

    @Override
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((a, b) -> b - a);
        for (int gift : gifts) {
            priorityQueue.add(gift);
        }
        for (int i = 0; i < k; i++) {
            int poll = priorityQueue.poll();
            priorityQueue.add((int) Math.sqrt(poll));
        }
        long ans = 0;
        while (!priorityQueue.isEmpty()) {
            ans += priorityQueue.poll();
        }
        return ans;
    }

    @Override
    public int[] vowelStrings(String[] words, int[][] queries) {
        final String meta = "aeiou";
        int length = words.length;
        int[] dp = new int[length];
        dp[0] = meta.contains(String.valueOf(words[0].charAt(0))) && meta.contains(String.valueOf(words[0].charAt(words[0].length() - 1))) ? 1 : 0;
        for (int i = 1; i < length; i++) {
            String word = words[i];
            boolean b = meta.contains(String.valueOf(word.charAt(0))) && meta.contains(String.valueOf(word.charAt(word.length() - 1)));
            dp[i] = dp[i - 1] + (b ? 1 : 0);
        }
        length = queries.length;
        int[] ans = new int[length];
        for (int i = 0; i < length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];
            ans[i] = dp[end] - dp[start] + (start > 0 && dp[start] > dp[start - 1] || start == 0 && dp[start] == 1 ? 1 : 0);
        }
        return ans;
    }

    @Override
    public long findTheArrayConcVal(int[] nums) {
        long ans = 0;
        int start = 0;
        int end = nums.length - 1;
        while (end - start > 0) {
            ans += Long.parseLong(nums[start++] + String.valueOf(nums[end--]));
        }
        return start == end ? ans + nums[end] : ans;
    }

    @Override
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long ans = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            int left = binarySearch(nums, i, lower - nums[i]);
            int right = binarySearch(nums, i, upper - nums[i] + 1);
            ans += right - left;
        }
        return ans;
    }

    private int binarySearch(int[] a, int right, int key) {
        int left = -1;
        while (left + 1 < right) {
            int mid = (left + right) >>> 1;
            if (a[mid] >= key) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }
}
