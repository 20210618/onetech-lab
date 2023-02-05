/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set.impl;

import cn.leetcode.set.Others;
import cn.leetcode.utils.ListNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * set.impl.Solution
 *
 * @author 13920
 * @since 2022/3/12
 */
class OthersImpl implements Others {
    /**
     * 1796. 字符串中第二大的数字
     *
     * @param s 一个混合字符串 s
     * @return 返回 s 中 第二大 的数字，如果不存在第二大的数字，请你返回 -1
     */
    @Override
    public int secondHighest(String s) {
        int ans = -1;
        int max = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int val = c - '0';
                if (val > max) {
                    ans = max;
                    max = val;
                } else if (val < max) {
                    ans = Math.max(ans, val);
                }
            }
        }
        return ans;
    }

    /**
     * 1801. 积压订单中的订单总数
     *
     * @param orders 一个二维整数数组 orders
     * @return 返回积压订单中的订单总数
     */
    @Override
    public int getNumberOfBacklogOrders(int[][] orders) {
        PriorityQueue<int[]> buy = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        PriorityQueue<int[]> sell = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for (int[] order : orders) {
            int price = order[0];
            int amount = order[1];
            if (order[2] == 0) {
                while (amount > 0 && !sell.isEmpty() && sell.peek()[0] <= price) {
                    int[] sellItem = sell.poll();
                    int value = Math.min(amount, sellItem[1]);
                    sellItem[1] -= value;
                    amount -= value;
                    if (sellItem[1] > 0) {
                        sell.offer(sellItem);
                    }
                }
                if (amount > 0) {
                    buy.offer(new int[]{price, amount});
                }
            } else {
                while (amount > 0 && !buy.isEmpty() && buy.peek()[0] >= price) {
                    int[] buyItem = buy.poll();
                    int value = Math.min(amount, buyItem[1]);
                    amount -= value;
                    buyItem[1] -= value;
                    if (buyItem[1] > 0) {
                        buy.offer(buyItem);
                    }
                }
                if (amount > 0) {
                    sell.offer(new int[]{price, amount});
                }
            }
        }
        int ans = 0;
        final int MOD = 1000000007;
        for (int[] ints : sell) {
            ans = (ans + ints[1]) % MOD;
        }
        for (int[] ints : buy) {
            ans = (ans + ints[1]) % MOD;
        }
        return ans;
    }

    /**
     * 1805. 字符串中不同整数的数目
     *
     * @param word 给你一个字符串 word ,该字符串由数字和小写英文字母组成
     * @return 返回对 word 完成替换后形成的不同整数的数目
     */
    @Override
    public int numDifferentIntegers(String word) {
        Set<String> set = new HashSet<>();
        int length = word.length();
        int right = 0;
        int left = 0;
        while (right < length) {
            while (left < length && !Character.isDigit(word.charAt(left))) {
                left++;
            }
            if (left == length) {
                break;
            }
            right = left + 1;
            while (right < length && Character.isDigit(word.charAt(right))) {
                right++;
            }
            while (right - left > 1 && word.charAt(left) == '0') {
                left++;
            }
            set.add(word.substring(left, right));
            left = right;
        }
        return set.size();
    }

    /**
     * 1806. 还原排列的最少操作步数
     *
     * @param n 一个偶数 n
     * @return 返回最小的非零操作步数
     */
    @Override
    public int reinitializePermutation(int n) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) {
            perm[i] = i;
        }
        int ans = 0;
        boolean flag = false;
        int[] array = new int[n];
        while (!flag) {
            flag = true;
            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) {
                    array[i] = perm[i / 2];
                } else {
                    array[i] = perm[(i + n - 1) / 2];
                }
                if (array[i] != i) {
                    flag = false;
                }
            }
            perm = Arrays.copyOf(array, n);
            ans++;
        }
        return ans;
    }

    /**
     * 1807. 替换字符串中的括号内容
     *
     * @param s         一个字符串 s, 它包含一些括号对, 每个括号中包含一个非空的键
     * @param knowledge 二维字符串数组 knowledge 表示键和对应的值
     * @return 返回替换所有括号对后的结果字符串
     */
    @Override
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>();
        for (List<String> strings : knowledge) {
            map.put(strings.get(0), strings.get(1));
        }
        int length = s.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (c == '(') {
                int start = ++i;
                while (s.charAt(i) != ')') {
                    i++;
                }
                ans.append(map.getOrDefault(s.substring(start, i), "?"));
            } else {
                ans.append(c);
            }
        }
        return ans.toString();
    }

    /**
     * 1812. 判断国际象棋棋盘中一个格子的颜色
     *
     * @param coordinates 给你一个字符串坐标 coordinates,表示国际象棋棋盘中一个格子的坐标
     * @return 如果所给格子的颜色是白色，请你返回 true，如果是黑色，请返回 false
     */
    @Override
    public boolean squareIsWhite(String coordinates) {
        return (coordinates.charAt(0) - 'a') % 2 == (coordinates.charAt(1) - '0') % 2;
    }

    /**
     * 1813. 句子相似性 III
     *
     * @param sentence1 一个句子 sentence1
     * @param sentence2 一个句子 sentence2
     * @return 如果 sentence1 和 sentence2 是相似的,返回 true ,否则返回 false
     */
    @Override
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] left = sentence1.split(" ");
        String[] right = sentence2.split(" ");
        int size = left.length;
        int length = right.length;
        int i = 0;
        while (i < size && i < length && left[i].equals(right[i])) {
            i++;
        }
        int j = 0;
        while (j < size - i && j < length - i && left[size - 1 - j].equals(right[length - 1 - j])) {
            j++;
        }
        return i + j == Math.min(size, length);
    }

    /**
     * 1814. 统计一个数组中好对子的数目
     *
     * @param nums 一个数组 nums
     * @return 返回好下标对的数目
     */
    @Override
    public int countNicePairs(int[] nums) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int num : nums) {
            int tmp = num;
            int reverseNum = 0;
            while (tmp > 0) {
                reverseNum = reverseNum * 10 + tmp % 10;
                tmp /= 10;
            }
            int value = num - reverseNum;
            frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
        }
        int ans = 0;
        final int mod = 1000000007;
        for (Integer value : frequencies.values()) {
            ans = (int) ((ans + (long) (value - 1) * value / 2 % mod) % mod);
        }
        return ans;
    }

    /**
     * 1817. 查找用户活跃分钟数
     *
     * @param logs 一个二维整数数组 logs 表示日志
     * @param k    统计结果是一个长度为 k 且下标从 1 开始计数的数组 answer
     * @return 返回上面描述的答案数组 answer
     */
    @Override
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        Map<Integer, Set<Integer>> map = new HashMap<>();
        for (int[] log : logs) {
            int key = log[0];
            map.putIfAbsent(key, new HashSet<>());
            map.get(key).add(log[1]);
        }
        int[] answer = new int[k];
        for (Set<Integer> value : map.values()) {
            answer[value.size() - 1]++;
        }
        return answer;
    }

    @Override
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
     * 1827. 最少操作使数组递增
     *
     * @param nums 一个整数数组 nums
     * @return 返回使 nums 严格递增的最少操作次数
     */
    @Override
    public int minOperations(int[] nums) {
        int ans = 0;
        int pre = nums[0] - 1;
        for (int num : nums) {
            pre = Math.max(pre + 1, num);
            ans += pre - num;
        }
        return ans;
    }

    /**
     * 1828. 统计一个圆中点的数目
     *
     * @param points  一个数组 points
     * @param queries 一个数组 queries
     * @return 返回一个数组 answer ,其中 answer[j]是第 j 个查询的答案
     */
    @Override
    public int[] countPoints(int[][] points, int[][] queries) {
        int length = queries.length;
        int[] answer = new int[length];
        for (int i = 0; i < length; i++) {
            int r = queries[i][2];
            int cnt = 0;
            for (int[] point : points) {
                int x = queries[i][0] - point[0];
                int y = queries[i][1] - point[1];
                if (x * x + y * y - r * r <= 0) {
                    cnt++;
                }
            }
            answer[i] = cnt;
        }
        return answer;
    }

    /**
     * 1832. 判断句子是否为全字母句
     *
     * @param sentence 一个仅由小写英文字母组成的字符串 sentence
     * @return 判断 sentence 是否为全字母句
     */
    @Override
    public boolean checkIfPangram(String sentence) {
        int ans = 0;
        for (char c : sentence.toCharArray()) {
            ans |= 1 << (c - 'a');
        }
        return ans == (1 << 26) - 1;
    }

    /**
     * 1945. 字符串转化后的各位数字之和
     *
     * @param s 一个由小写字母组成的字符串 s
     * @param k 一个整数 k
     * @return 返回执行上述操作后得到的结果整数
     */
    @Override
    public int getLucky(String s, int k) {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < k; i++) {
            int sum = 0;
            if (i == 0) {
                for (char c : s.toCharArray()) {
                    str.append(c - 'a' + 1);
                }
            }
            String temp = str.toString();
            for (char c : temp.toCharArray()) {
                sum += c - '0';
            }
            str.delete(0, str.length());
            str.append(sum);
        }
        return Integer.parseInt(str.toString());
    }

    /**
     * 1971. 寻找图中是否存在路径
     *
     * @param n           一个具有 n 个顶点的双向图
     * @param edges       图中的边用一个二维整数数组 edges 表示
     * @param source      顶点 source
     * @param destination 顶点 destination
     * @return 是否存在从顶点 source 开始，到顶点 destination 结束的有效路径
     */
    @Override
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> matrix = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            matrix.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];
            matrix.get(x).add(y);
            matrix.get(y).add(x);
        }
        boolean[] visited = new boolean[n];
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(source);
        visited[source] = true;
        while (!deque.isEmpty()) {
            int vertex = deque.poll();
            if (vertex == destination) {
                break;
            }
            List<Integer> list = matrix.get(vertex);
            for (Integer integer : list) {
                if (!visited[integer]) {
                    deque.push(integer);
                    visited[integer] = true;
                }
            }
        }
        return visited[destination];
    }

    /**
     * 2011. 执行操作后的变量值
     *
     * @param operations 一个字符串数组 operations
     * @return 返回执行所有操作后，X 的最终值
     */
    @Override
    public int finalValueAfterOperations(String[] operations) {
        int ans = 0;
        for (String operation : operations) {
            ans += operation.charAt(1) == '-' ? -1 : 1;
        }
        return ans;
    }

    @Override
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

    @Override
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

    @Override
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
     * 2032. 至少在两个数组中出现的值
     *
     * @param nums1 三个整数数组 nums1
     * @param nums2 三个整数数组 nums2
     * @param nums3 三个整数数组 nums3
     * @return 构造并返回一个 元素各不相同的数组，且由至少在两个数组中出现的所有值组成
     */
    @Override
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums1) {
            map.put(i, 1);
        }
        for (int i : nums2) {
            map.put(i, map.getOrDefault(i, 0) | 2);
        }
        for (int i : nums3) {
            map.put(i, map.getOrDefault(i, 0) | 4);
        }
        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer value = entry.getValue();
            if ((value & (value - 1)) != 0) {
                ans.add(entry.getKey());
            }
        }
        return ans;
    }

    /**
     * 2037. 使每位学生都有座位的最少移动次数
     *
     * @param seats    一个长度为 n 的数组 seats
     * @param students 一个长度为 n 的数组 students
     * @return 返回使所有学生都有座位坐的最少移动次数
     */
    @Override
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int ans = 0;
        int length = seats.length;
        for (int i = 0; i < length; i++) {
            ans += Math.abs(students[i] - seats[i]);
        }
        return ans;
    }

    /**
     * 2042. 检查句子中的数字是否递增
     *
     * @param s 一个表示句子的字符串 s
     * @return 如果s 中的全部数字是否从左到右严格递增, 返回 true, 否则返回 false
     */
    @Override
    public boolean areNumbersAscending(String s) {
        int pre = -1;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            if (Character.isDigit(s.charAt(i))) {
                int sum = 0;
                while (i < length && Character.isDigit(s.charAt(i))) {
                    sum = sum * 10 + s.charAt(i) - '0';
                    i++;
                }
                if (sum <= pre) {
                    return false;
                }
                pre = sum;
            }
        }
        return true;
    }

    @Override
    public int minimumSum(int num) {
        int[] array = new int[4];
        int index = 0;
        for (char val : Integer.toString(num).toCharArray()) {
            array[index++] = val - '0';
        }
        Arrays.sort(array);
        return (array[0] + array[1]) * 10 + array[2] + array[3];
    }

    @Override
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
     * 2180. 统计各位数字之和为偶数的整数个数
     *
     * @param num 一个正整数 num
     * @return 返回小于或等于 num 且各位数字之和为偶数的正整数的数目
     */
    @Override
    public int countEven(int num) {
        int count = 0;
        for (int i = 1; i < num + 1; i++) {
            String value = Integer.toString(i);
            int sum = 0;
            for (int j = 0; j < value.length(); j++) {
                sum = value.charAt(j) - '0' + sum;
            }
            if (sum % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * 2185. 统计包含给定前缀的字符串
     *
     * @param words 一个字符串数组 words
     * @param pref  一个字符串 pref
     * @return 返回 words 中以 pref 作为 前缀 的字符串的数目
     */
    @Override
    public int prefixCount(String[] words, String pref) {
        return (int) Arrays.stream(words).filter(word -> word.startsWith(pref)).count();
    }

    @Override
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

    @Override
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

    /**
     * 2283. 判断一个数的数字计数是否等于数位的值
     *
     * @param num 一个下标从 0 开始长度为 n 的字符串 num, 它只包含数字
     * @return 返回 true ,否则返回 false
     */
    @Override
    public boolean digitCount(String num) {
        int[] digit = new int[10];
        for (char c : num.toCharArray()) {
            digit[c - '0']++;
        }
        int length = num.length();
        for (int i = 0; i < length; i++) {
            if (num.charAt(i) - '0' != digit[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 2287. 重排字符形成目标字符串
     *
     * @param s      字符串 s
     * @param target 字符串 target
     * @return 返回可以形成 target 的最大副本数
     */
    @Override
    public int rearrangeCharacters(String s, String target) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int validNum = 0;
        while (true) {
            for (char c : target.toCharArray()) {
                if (count[c - 'a'] > 0) {
                    count[c - 'a']--;
                    validNum++;
                } else {
                    return validNum / target.length();
                }
            }
        }
    }

    /**
     * 2293. 极大极小游戏
     *
     * @param nums 一个下标从 0 开始的整数数组 nums ,其长度是 2 的幂
     * @return 返回 nums 中剩下的那个数字
     */
    @Override
    public int minMaxGame(int[] nums) {
        for (int i = nums.length / 2; i > 0; i /= 2) {
            for (int j = 0; j < i; j++) {
                if (j % 2 == 0) {
                    nums[j] = Math.min(nums[j * 2], nums[j * 2 + 1]);
                } else {
                    nums[j] = Math.max(nums[j * 2], nums[j * 2 + 1]);
                }
            }
        }
        return nums[0];
    }

    /**
     * 2299. 强密码检验器 II
     *
     * @param password 一个字符串 password
     * @return password是一个强密码，返回 true，否则返回 false
     */
    @Override
    public boolean strongPasswordCheckerII(String password) {
        if (password.length() < 8) {
            return false;
        }
        byte exist = 0;
        char pre = ' ';
        for (char ch : password.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                exist |= 1;
            } else if (Character.isUpperCase(ch)) {
                exist |= 2;
            } else if (Character.isDigit(ch)) {
                exist |= 4;
            } else {
                for (char c : "!@#$%^&*()-+".toCharArray()) {
                    if (ch == c) {
                        exist |= 8;
                        break;
                    }
                }
            }
            if (ch == pre) {
                exist |= 16;
            }
            pre = ch;
        }
        return exist == 15;
    }

    /**
     * 2303. 计算应缴税款总额
     *
     * @param brackets 一个下标从 0 开始的二维整数数组 brackets
     * @param income   一个整数 income 表示总收入
     * @return 返回你需要缴纳的税款总额
     */
    @Override
    public double calculateTax(int[][] brackets, int income) {
        double answer = 0;
        int[] pre = {0, brackets[0][1]};
        for (int[] bracket : brackets) {
            int part = bracket[0] - pre[0];
            if (part >= income) {
                answer += income * bracket[1];
                break;
            } else {
                income -= part;
                answer += part * bracket[1];
            }
            pre = bracket;
        }
        return answer / 100.0;
    }

    /**
     * 2309. 兼具大小写的最好英文字母
     *
     * @param s 一个由英文字母组成的字符串 s
     * @return 找出并返回 s 中的最好英文字母
     */
    @Override
    public String greatestLetter(String s) {
        int upper = 0;
        int lower = 0;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) {
                upper |= 1 << (c - 'A');
            } else {
                lower |= 1 << (c - 'a');
            }
        }
        for (int i = 26; i > 0; i--) {
            if ((upper & lower & (1 << (i - 1))) != 0) {
                return String.valueOf((char) (i - 1 + 'A'));
            }
        }
        return "";
    }

    /**
     * 2315. 统计星号
     *
     * @param s 一个字符串 s
     * @return 返回不在竖线对之间，s 中 '*' 的数目
     */
    @Override
    public int countAsterisks(String s) {
        int ans = 0;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            if (s.charAt(i) == '|') {
                i++;
                while (s.charAt(i) != '|') {
                    i++;
                }
            }
            ans += s.charAt(i) == '*' ? 1 : 0;
        }
        return ans;
    }

    @Override
    public boolean checkXMatrix(int[][] grid) {
        int n = grid.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((grid[i][j] == 0) == (i == j || i + j + 1 == n)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public String decodeMessage(String key, String message) {
        char[] map = new char[26];
        char cur = 'a';
        for (char c : key.toCharArray()) {
            if (c != ' ' && map[c - 'a'] == 0) {
                map[c - 'a'] = cur++;
            }
        }
        char[] ans = message.toCharArray();
        int length = message.length();
        for (int i = 0; i < length; i++) {
            if (ans[i] != ' ') {
                ans[i] = map[ans[i] - 'a'];
            }
        }
        return String.valueOf(ans);
    }

    /**
     * 2351. 第一个出现两次的字母
     *
     * @param s 一个由小写英文字母组成的字符串 s
     * @return 返回第一个出现两次的字母
     */
    @Override
    public char repeatedCharacter(String s) {
        Set<Character> set = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (set.contains(c)) {
                return c;
            }
            set.add(c);
        }
        return s.charAt(0);
    }

    /**
     * 2487. 从链表中移除节点
     *
     * @param head 给你一个链表的头节点 head
     * @return 返回修改后链表的头节点 head
     */
    @Override
    public ListNode removeNodes(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode node = removeNodes(head.next);
        if (head.next == null) {
            return node;
        }
        if (head.val < node.val) {
            return node;
        }
        head.next = node;
        return head;
    }

    /**
     * 2488. 统计中位数为 K 的子数组
     *
     * @param nums 给你一个长度为 n 的数组 nums
     * @param k    给你一个正整数 k
     * @return 统计并返回 num 中的 中位数 等于 k 的非空子数组的数目
     */
    @Override
    public int countSubArrays(int[] nums, int k) {
        int pos = 0;
        int length = nums.length;
        while (pos < length && nums[pos] != k) {
            pos++;
        }
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int c = 0, i = pos + 1; i < length; i++) {
            c += nums[i] > k ? 1 : -1;
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int ans = map.get(0) + map.getOrDefault(1, 0);
        for (int c = 0, i = pos - 1; i >= 0; i--) {
            c += nums[i] < k ? 1 : -1;
            ans += map.getOrDefault(c, 0) + map.getOrDefault(c + 1, 0);
        }
        return ans;
    }
}
