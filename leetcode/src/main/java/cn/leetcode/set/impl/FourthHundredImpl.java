/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set.impl;

import cn.leetcode.set.FourthHundred;
import cn.leetcode.utils.CommonUtils;
import cn.leetcode.utils.ListNode;
import cn.leetcode.utils.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.stream.Collectors;

/**
 * FourthHundredImpl
 *
 * @author xinyuxinyuan
 * @since 2023/1/10 0:10
 */
public class FourthHundredImpl implements FourthHundred {
    @Override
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
     * 541. 反转字符串 II
     *
     * @param s 给定一个字符串 s
     * @param k 给定一个整数 k
     * @return 返回反转字符串
     */
    @Override
    public String reverseStr(String s, int k) {
        int length = s.length();
        char[] chars = s.toCharArray();
        for (int i = 0; i < length; i += 2 * k) {
            int j = Math.min(i + k, length) - 1;
            swap(chars, i, j);
        }
        return String.valueOf(chars);
    }

    /**
     * 557. 反转字符串中的单词 III
     *
     * @param s 给定一个字符串 s
     * @return 反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序
     */
    @Override
    public String reverseWords(String s) {
        int length = s.length();
        char[] chars = s.toCharArray();
        for (int i = 0; i < length; i++) {
            int left = i;
            while (i < length && s.charAt(i) != ' ') {
                i++;
            }
            int right = i - 1;
            swap(chars, left, right);
        }
        return String.valueOf(chars);
    }

    private void swap(char[] chars, int left, int right) {
        while (left < right) {
            chars[left] = (char) (chars[left] ^ chars[right]);
            chars[right] = (char) (chars[left] ^ chars[right]);
            chars[left] = (char) (chars[left] ^ chars[right]);
            left++;
            right--;
        }
    }

    @Override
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

    @Override
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        // TODO
        List<Integer> ans = Arrays.stream(arr).boxed().sorted(((o1, o2) -> o1.intValue() == o2.intValue() ? 0 : Math.abs(o1 - x) - Math.abs(o2 - x))).collect(Collectors.toList());
        ans = ans.subList(0, k);
        Collections.sort(ans);
        return ans;
    }

    @Override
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

    @Override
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

    @Override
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

    @Override
    public boolean hasAlternatingBits(int n) {
        long sum = n % 2 == 0 ? 0 : 1;
        while (sum < n) {
            //这里注意 ？ 的优先级低于 +
            sum = sum * 4 + (sum % 2 == 0 ? 2 : 1);
        }
        return sum == n;
    }

    /**
     * 696. 计数二进制子串
     *
     * @param s 给定一个字符串 s
     * @return 返回具有相同数量 0 和 1 的非空（连续）子字符串的数量
     */
    @Override
    public int countBinarySubstrings(String s) {
        int ans = 0;
        int latest = 0;
        int length = s.length();
        for (int i = 0; i < length; ) {
            int cnt = 0;
            char c = s.charAt(i);
            while (i < length && s.charAt(i) == c) {
                i++;
                cnt++;
            }
            ans += Math.min(cnt, latest);
            latest = cnt;
        }
        return ans;
    }

    @Override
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
     * 775. 全局倒置与局部倒置
     *
     * @param nums 给你一个长度为 n 的整数数组 nums
     * @return 当数组 nums 中全局倒置的数量等于局部倒置的数量时，返回 true ；否则，返回 false
     */
    @Override
    public boolean isIdealPermutation(int[] nums) {
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            if (Math.abs(i - nums[i]) > 1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int numTilings(int n) {
        int mod = 1000000007;
        int[][] dp = new int[n + 1][4];
        dp[0][3] = 1;
        for (int i = 0; i < n; i++) {
            dp[i + 1][0] = dp[i][3];
            dp[i + 1][1] = (dp[i][0] + dp[i][2]) % mod;
            dp[i + 1][2] = (dp[i][0] + dp[i][1]) % mod;
            dp[i + 1][3] = ((((dp[i][0] + dp[i][1]) % mod) + dp[i][2]) % mod + dp[i][3]) % mod;
        }
        return dp[n][3];
    }

    /**
     * 791. 自定义字符串排序
     *
     * @param order 给定两个字符串 order 和 s
     * @param s     给定两个字符串 order 和 s
     * @return 返回满足这个性质的 s 的任意排列
     */
    @Override
    public String customSortString(String order, String s) {
        int[] chars = new int[26];
        for (char c : s.toCharArray()) {
            chars[c - 'a']++;
        }
        StringBuilder ans = new StringBuilder();
        for (char c : order.toCharArray()) {
            int index = c - 'a';
            while (chars[index] > 0) {
                ans.append(c);
                chars[index]--;
            }
        }
        for (int i = 0; i < 26; i++) {
            while (chars[i] > 0) {
                ans.append((char) (i + 'a'));
                chars[i]--;
            }
        }
        return ans.toString();
    }

    /**
     * 792. 匹配子序列的单词数
     *
     * @param s     给定字符串 s
     * @param words 给定字符串数组 words
     * @return 返回 words[i] 中是s的子序列的单词个数
     */
    @Override
    public int numMatchingSubseq(String s, String[] words) {
        Queue<int[]>[] p = new Queue[26];
        for (int i = 0; i < 26; ++i) {
            p[i] = new ArrayDeque<int[]>();
        }
        for (int i = 0; i < words.length; ++i) {
            p[words[i].charAt(0) - 'a'].offer(new int[]{i, 0});
        }
        int res = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            int len = p[c - 'a'].size();
            while (len > 0) {
                int[] t = p[c - 'a'].poll();
                if (t[1] == words[t[0]].length() - 1) {
                    ++res;
                } else {
                    ++t[1];
                    p[words[t[0]].charAt(t[1]) - 'a'].offer(t);
                }
                --len;
            }
        }
        return res;
    }

    @Override
    public int smallestDistancePair(int[] nums, int k) {
        // TODO
        return -1;
    }

    @Override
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

    @Deprecated
    public char nextGreatestLetter() {
        // 方法一
        char[] letters = "{'b'}".toCharArray();
        char target = 'm';
        int ch = (target - 'a' + 1) % 26;
        for (char key : letters) {
            if (key - 'a' >= ch) {
                return key;
            }
        }
        return letters[0];
    }

    @Override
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

    @Override
    public int reachNumber(int target) {
        int numMoves = 0;
        target = Math.abs(target);
        do {
            numMoves++;
        }
        while ((numMoves + 1) * numMoves / 2 < target);
        target -= (numMoves + 1) * numMoves / 2;
        return target % 2 == 0 ? numMoves : numMoves + 1 + numMoves % 2;
    }

    @Override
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
     * 795. 区间子数组个数
     *
     * @param nums  给你一个整数数组 nums
     * @param left  给你一个整数 left
     * @param right 给你一个整数 right
     * @return 找出 nums 中连续、非空且其中最大元素在范围 [left, right] 内的子数组的个数
     */
    @Override
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int left1 = -1;
        int left2 = -1;
        int ans = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            if (left <= nums[i] && nums[i] <= right) {
                left1 = i;
            } else if (nums[i] > right) {
                left2 = i;
                left1 = -1;
            }
            if (left1 != -1) {
                ans += left1 - left2;
            }
        }
        return ans;
    }

    @Override
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    /**
     * 799. 香槟塔
     *
     * @param poured      倾倒香槟总杯数
     * @param query_row   行数
     * @param query_glass 杯子的位置数
     * @return 返回第 i 行 j 个玻璃杯所盛放的香槟占玻璃杯容积的比例（ i 和 j 都从0开始）。
     */
    @Override
    public double champagneTower(int poured, int query_row, int query_glass) {
        double[] row = {poured};
        for (int i = 1; i <= query_row; i++) {
            double[] nextRow = new double[i + 1];
            for (int j = 0; j < i; j++) {
                double volume = row[j];
                if (volume > 1) {
                    nextRow[j] += (volume - 1) / 2;
                    nextRow[j + 1] += (volume - 1) / 2;
                }
            }
            row = nextRow;
        }
        return Math.min(1, row[query_glass]);
    }

    @Override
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
     * 805. 数组的均值分割
     *
     * @param nums 给定你一个整数数组 nums
     * @return 要将 nums 数组中的每个元素移动到 A 数组 或者 B 数组中，
     * 使得 A 数组和 B 数组不为空，average(A) == average(B) 。
     * 如果可以完成则返回true ，否则返回 false  。
     */
    @Override
    public boolean splitArraySameAverage(int[] nums) {
        if (nums.length == 1) {
            return false;
        }
        int n = nums.length;
        int m = n / 2;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        boolean isPossible = false;
        for (int i = 1; i <= m; i++) {
            if (sum * i % n == 0) {
                isPossible = true;
                break;
            }
        }
        if (!isPossible) {
            return false;
        }
        Set<Integer>[] dp = new Set[m + 1];
        for (int i = 0; i <= m; i++) {
            dp[i] = new HashSet<>();
        }
        dp[0].add(0);
        for (int num : nums) {
            for (int i = m; i >= 1; i--) {
                for (int x : dp[i - 1]) {
                    int curr = x + num;
                    if (curr * n == sum * i) {
                        return true;
                    }
                    dp[i].add(curr);
                }
            }
        }
        return false;
    }

    /**
     * 808. 分汤
     *
     * @param n 有 A 和 B 两种类型 的汤。一开始每种类型的汤有 n 毫升
     * @return 需要返回的值：汤 A 先分配完的概率 + 汤 A 和汤 B 同时分配完的概率 / 2。
     */
    @Override
    public double soupServings(int n) {
        n = (int) Math.ceil((double) n / 25);
        if (n >= 179) {
            return 1.0;
        }
        double[][] dp = new double[n + 1][n + 1];
        dp[0][0] = 0.5;
        for (int i = 1; i <= n; i++) {
            dp[0][i] = 1;
        }
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < n + 1; j++) {
                dp[i][j] = (dp[Math.max(0, i - 4)][j] +
                        dp[Math.max(0, i - 3)][Math.max(0, j - 1)] +
                        dp[Math.max(0, i - 2)][Math.max(0, j - 2)] +
                        dp[Math.max(0, i - 1)][Math.max(0, j - 3)]) / 4;
            }
        }
        return dp[n][n];
    }

    /**
     * 809. 情感丰富的文字
     *
     * @param s     给定一个字符串 S
     * @param words 输入一组查询单词
     * @return 输出其中可扩张的单词数量
     */
    @Override
    public int expressiveWords(String s, String[] words) {
        int ans = 0;
        int length = s.length();
        for (String word : words) {
            int index = 0;
            int indexBack = 0;
            int size = word.length();
            while (index < length && indexBack < size) {
                char c = s.charAt(index);
                if (c != word.charAt(indexBack)) {
                    break;
                }
                int count = 0;
                while (index < length && c == s.charAt(index)) {
                    count++;
                    index++;
                }
                int cnt = 0;
                while (indexBack < size && c == word.charAt(indexBack)) {
                    indexBack++;
                    cnt++;
                }
                if (count < cnt || count != cnt && count < 3) {
                    indexBack = 0;
                    break;
                }
            }
            if (index == length && indexBack == size) {
                ans++;
            }
        }
        return ans;
    }

    @Override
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

    @Override
    public List<String> ambiguousCoordinates(String s) {
        int length = s.length() - 2;
        s = s.substring(1, length + 1);
        List<String> ans = new ArrayList<>();
        for (int i = 1; i < length; i++) {
            List<String> ls = getString(s.substring(0, i));
            if (ls.isEmpty()) {
                continue;
            }
            List<String> rs = getString(s.substring(i));
            if (rs.isEmpty()) {
                continue;
            }
            for (String l : ls) {
                for (String r : rs) {
                    ans.add("(" + l + ", " + r + ")");
                }
            }
        }
        return ans;
    }

    private List<String> getString(String s) {
        List<String> list = new ArrayList<>();
        if (s.charAt(0) != '0' || "0".equals(s)) {
            list.add(s);
        }
        int length = s.length();
        for (int i = 1; i < length; i++) {
            if ((i != 1 && s.charAt(0) == 0) || s.charAt(length - 1) == '0') {
                continue;
            }
            list.add(s.substring(0, i) + "." + s.substring(i));
        }
        return list;
    }

    @Override
    public int scoreOfParentheses(String s) {
        return 0;
    }

    @Override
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

    @Override
    public int nthMagicalNumber(int n, int a, int b) {
        long left = Math.min(a, b);
        long right = (long) n * Math.min(a, b);
        int c = lcm(a, b);
        while (left <= right) {
            long mid = left + (right - left) / 2;
            long cnt = mid / a + mid / b - mid / c;
            if (cnt >= n) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return (int) ((right + 1) % 1000000007);
    }

    private int lcm(int a, int b) {
        return a * b / gcd(a, b);
    }

    private int gcd(int a, int b) {
        return b != 0 ? gcd(b, a % b) : a;
    }

    @Override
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

    @Override
    public int sumSubseqWidths(int[] nums) {
        Arrays.sort(nums);
        final int mod = 1000000007;
        int length = nums.length;
        long x = nums[0];
        long ans = 0;
        long y = 2;
        for (int i = 1; i < length; i++) {
            ans = (ans + nums[i] * (y - 1) - x) % mod;
            x = (x * 2 + nums[i]) % mod;
            y = y * 2 % mod;
        }
        return (int) ((ans + mod) % mod);
    }

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
    public boolean isBoomerang(int[][] points) {
        int[] x = {points[0][0] - points[1][0], points[0][1] - points[1][1]};
        int[] y = {points[0][0] - points[2][0], points[0][1] - points[2][1]};
        return x[0] * y[1] - x[1] * y[0] != 0;
    }

    @Override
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

    @Override
    public boolean parseBoolExpr(String expression) {
        Stack<Character> cal = new Stack<>();
        for (char val : expression.toCharArray()) {
            if (val == ')') {
                char peek = cal.pop();
                StringBuilder tmpExp = new StringBuilder();
                while (peek != '(') {
                    tmpExp.append(peek);
                    peek = cal.pop();
                }
                tmpExp.append(cal.pop()).reverse();
                boolean result = false;
                switch (tmpExp.charAt(0)) {
                    case '!' -> result = tmpExp.charAt(1) == 'f';
                    case '&' -> result = !tmpExp.toString().contains("f");
                    case '|' -> result = tmpExp.toString().contains("t");
                    default -> {
                    }
                }
                cal.push(result ? 't' : 'f');
            } else {
                cal.push(val);
            }
        }
        return cal.peek() == 't';
    }

    @Override
    public String alphabetBoardPath(String target) {
        int current_x = 0;
        int current_y = 0;
        StringBuilder answer = new StringBuilder();
        for (char ch : target.toCharArray()) {
            int dist_x = current_x - (ch - 'a') / 5;
            int dist_y = current_y - (ch - 'a') % 5;
            if (dist_x > 0) {
                answer.append("U".repeat(dist_x));
            }
            if (dist_y > 0) {
                answer.append("L".repeat(dist_y));
            }
            if (dist_x < 0) {
                answer.append("D".repeat(-dist_x));
            }
            if (dist_y < 0) {
                answer.append("R".repeat(-dist_y));
            }
            answer.append("!");
            current_x -= dist_x;
            current_y -= dist_y;
        }
        return answer.toString();
    }

    @Override
    public List<String> removeSubfolders(String[] folder) {
        Arrays.sort(folder, Comparator.comparing(String::length));
        List<String> answer = new ArrayList<>();
        answer.add(folder[0]);
        for (int i = folder.length - 1; i > 0; i--) {
            boolean flag = true;
            for (int j = 0; j < i; j++) {
                if (folder[i].substring(0, folder[i].lastIndexOf("/")).startsWith(folder[j])) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                answer.add(folder[i]);
            }
        }
        return answer;
    }

    @Override
    public int balancedString(String s) {
        int[] cnt = new int['X'];
        for (char c : s.toCharArray()) {
            cnt[c]++;
        }
        int length = s.length();
        int ave = length / 4;
        if (cnt['Q'] == ave && cnt['W'] == ave && cnt['E'] == ave && cnt['R'] == ave) {
            return 0;
        }
        int ans = length;
        int left = 0;
        for (int right = 0; right < length; right++) {
            cnt[s.charAt(right)]--;
            while (cnt['Q'] <= ave && cnt['W'] <= ave && cnt['E'] <= ave && cnt['R'] <= ave) {
                ans = Math.min(ans, right - left + 1);
                cnt[s.charAt(left++)]++;
            }
        }
        return ans;
    }

    @Override
    public boolean isGoodArray(int[] nums) {
        int pre = nums[0];
        for (int num : nums) {

            while (num != 0) {
                int tmp = pre;
                pre = num;
                num = tmp % num;
            }
            if (pre == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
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

    @Override
    public List<String> alertNames(String[] keyName, String[] keyTime) {
        Map<String, List<Integer>> map = new HashMap<>();
        int length = keyName.length;
        for (int i = 0; i < length; i++) {
            String name = keyName[i];
            map.putIfAbsent(name, new ArrayList<>());
            int time = Integer.parseInt(keyTime[i].substring(0, 2)) * 60 + Integer.parseInt(keyTime[i].substring(3));
            map.get(name).add(time);
        }
        List<String> answer = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> entry : map.entrySet()) {
            List<Integer> times = entry.getValue();
            Collections.sort(times);
            int size = times.size();
            for (int i = 2; i < size; i++) {
                if (times.get(i) - times.get(i - 2) <= 60) {
                    answer.add(entry.getKey());
                    break;
                }
            }
        }
        Collections.sort(answer);
        return answer;
    }

    @Override
    public int[] bestCoordinate(int[][] towers, int radius) {
        int left = 0;
        int right = 0;
        int up = 0;
        int down = 0;
        for (int[] tower : towers) {
            left = Math.min(left, tower[0]);
            right = Math.max(right, tower[0]);
            down = Math.min(down, tower[1]);
            up = Math.max(up, tower[1]);
        }
        int max = 0;
        int[] ans = new int[2];
        for (int i = left; i < right + 1; i++) {
            for (int j = down; j < up + 1; j++) {
                int count = 0;
                for (int[] tower : towers) {
                    double distance = Math.pow(i - tower[0], 2) + Math.pow(j - tower[1], 2);
                    if (distance <= radius * radius) {
                        count += Math.floor(tower[2] / (Math.sqrt(distance) + 1));
                    }
                }
                if (count > max) {
                    max = count;
                    ans[0] = i;
                    ans[1] = j;
                } else if (count == max) {
                    if (ans[0] > i) {
                        ans[0] = i;
                        ans[1] = j;
                    } else if (ans[0] == i && ans[1] > j) {
                        ans[1] = j;
                    }
                }
            }
        }
        return ans;
    }

    @Override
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

    @Override
    public String getSmallestString(int n, int k) {
        char[] ans = new char[n];
        for (int i = 0; i < n; i++) {
            int lower = Math.max(1, k - (n - i - 1) * 26);
            k -= lower;
            ans[i] = (char) ('a' + lower - 1);
        }
        return String.valueOf(ans);
    }

    /**
     * 1664. 生成平衡数组的方案数
     *
     * @param nums 一个整数数组 nums
     * @return 返回删除操作后，剩下的数组 nums 是平衡数组的方案数
     */
    @Override
    public int waysToMakeFair(int[] nums) {
        int s = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            s += (i & 1) == 0 ? nums[i] : -nums[i];
        }
        int ans = 0;
        for (int i = 0; i < length; i++) {
            s -= (i & 1) == 0 ? nums[i] : -nums[i];
            ans += s == 0 ? 1 : 0;
            s -= (i & 1) == 0 ? nums[i] : -nums[i];
        }
        return ans;
    }

    @Override
    public int maxRepeating(String sequence, String word) {
        int k = sequence.length() / word.length();
        while (k > 0) {
            if (sequence.contains(word.repeat(k--))) {
                return k;
            }
        }
        return 0;
    }

    @Override
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode dummy = list1;
        for (int i = 0; i < a - 1; i++) {
            list1 = list1.next;
        }
        ListNode pre = list1;
        for (int i = 0; i < b - a + 2; i++) {
            list1 = list1.next;
        }
        pre.next = list2;
        while (list2.next != null) {
            list2 = list2.next;
        }
        list2.next = list1;
        return dummy;
    }

    @Override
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

    @Override
    public String interpret(String command) {
        int length = command.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < length; i++) {
            char val = command.charAt(i);
            if (val == '(') {
                if (command.charAt(i + 1) == ')') {
                    ans.append('o');
                    i++;
                } else {
                    ans.append("al");
                    i += 3;
                }
            } else {
                ans.append(val);
            }
        }
        return ans.toString();
    }

    @Override
    public int countConsistentStrings(String allowed, String[] words) {
        int ans = 0;
        Set<Character> distinct = new HashSet<>();
        for (char c : allowed.toCharArray()) {
            distinct.add(c);
        }
        for (String word : words) {
            boolean exist = true;
            for (char c : word.toCharArray()) {
                if (!distinct.contains(c)) {
                    exist = false;
                    break;
                }
            }
            ans += exist ? 1 : 0;
        }
        return ans;
    }

    @Override
    public boolean halvesAreAlike(String s) {
        Set<Character> meta = new HashSet<>();
        meta.add('a');
        meta.add('e');
        meta.add('i');
        meta.add('o');
        meta.add('u');
        int balance = 0;
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            balance += meta.contains(Character.toLowerCase(s.charAt(left++))) ? 1 : 0;
            balance -= meta.contains(Character.toLowerCase(s.charAt(right--))) ? 1 : 0;
        }
        return balance == 0;
    }

    /**
     * 1710. 卡车上的最大单元数
     *
     * @param boxTypes  给你一个二维数组 boxTypes ，
     *                  其中 boxTypes[i] = [numberOfBoxes[i], numberOfUnitsPerBoxi]
     * @param truckSize 整数 truckSize 表示卡车上可以装载 箱子 的 最大数量
     * @return 返回卡车可以装载单元的最大总数
     */
    @Override
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);
        int ans = 0;
        for (int[] boxType : boxTypes) {
            int size = boxType[1];
            if (size < truckSize) {
                truckSize -= size;
                ans += boxType[0] * size;
            } else {
                ans += boxType[0] * truckSize;
                break;
            }
        }
        return ans;
    }

    /**
     * 1732. 找到最高海拔
     *
     * @param gain 给你一个长度为 n 的整数数组 gain ，其中 gain[i] 是点 i 和点 i + 1
     *             的净海拔高度差（0 <= i < n）
     * @return 返回最高点的海拔
     */
    @Override
    public int largestAltitude(int[] gain) {
        int ans = 0;
        int current = 0;
        for (int i : gain) {
            current += i;
            ans = Math.max(ans, current);
        }
        return ans;
    }

    /**
     * 1739. 放置盒子
     *
     * @param n 一个整数 n
     * @return 返回接触地面的盒子的最少可能数量
     */
    @Override
    public int minimumBoxes(int n) {
        int i = (int) Math.pow(6.0 * n, 1.0 / 3);
        if (((long) i * (i + 1) * (i + 2) / 6) - n < 0) {
            i++;
        }
        n -= (long) i * (i - 1) * (i + 1) / 6;
        int j = (int) Math.ceil((Math.sqrt((long) 8 * n + 1) - 1) / 2);
        return (i - 1) * i / 2 + j;
    }

    /**
     * 1742. 盒子中小球的最大数量
     *
     * @param lowLimit  给你一个整数 lowLimit
     * @param highLimit 给你一个整数 highLimit
     * @return 返回放有最多小球的盒子中的小球数量
     */
    @Override
    public int countBalls(int lowLimit, int highLimit) {
        int ans = 0;
        Map<Integer, Integer> storage = new HashMap<>();
        for (int i = lowLimit; i < highLimit + 1; i++) {
            int sum = 0;
            int val = i;
            while (val > 0) {
                sum += val % 10;
                val /= 10;
            }
            val = storage.getOrDefault(sum, 0) + 1;
            storage.put(sum, val);
            ans = Math.max(ans, val);
        }
        return ans;
    }

    /**
     * 1750. 删除字符串两端相同字符后的最短长度
     *
     * @param s 一个只包含字符 'a'，'b' 和 'c' 的字符串 s
     * @return 返回对字符串 s 执行上面操作任意次以后（可能 0 次），能得到的最短长度
     */
    @Override
    public int minimumLength(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right && s.charAt(left) == s.charAt(right)) {
            char val = s.charAt(left++);
            while (left <= right && s.charAt(left) == val) {
                left++;
            }
            while (left <= right && s.charAt(right) == val) {
                right--;
            }
        }
        return right - left + 1;
    }

    /**
     * 1752. 检查数组是否经排序和轮转得到
     *
     * @param nums 给你一个数组 nums
     * @return 返回 nums 是否能够由源数组轮转若干位置（包括 0 个位置）得到
     */
    @Override
    public boolean check(int[] nums) {
        int spot = 0;
        int length = nums.length;
        for (int i = 0; i < length - 1; i++) {
            if (nums[i] - nums[i + 1] > 0) {
                spot = i + 1;
                break;
            }
        }
        if (spot == 0) {
            return true;
        }
        for (int i = spot; i < length - 1; i++) {
            if (nums[i] - nums[i + 1] > 0) {
                return false;
            }
        }
        return nums[length - 1] <= nums[0];
    }

    /**
     * 1753. 移除石子的最大得分
     *
     * @param a 三个整数 a 、b 和 c
     * @param b 三个整数 a 、b 和 c
     * @param c 三个整数 a 、b 和 c
     * @return 返回可以得到的最大分数
     */
    @Override
    public int maximumScore(int a, int b, int c) {
        int sum = a + b + c;
        int maxValue = Math.max(a, Math.max(b, c));
        return Math.min(sum / 2, sum - maxValue);
    }

    /**
     * 1759. 统计同构子字符串的数目
     *
     * @param s 一个字符串 s
     * @return 返回 s 中同构子字符串的数目。由于答案可能很大，只需返回对 1000000007 取余后的结果
     */
    @Override
    public int countHomogenous(String s) {
        int cnt = 0;
        long ans = 0;
        char pre = s.charAt(0);
        final int MOD = 1000000007;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char val = s.charAt(i);
            if (pre == val) {
                cnt++;
            } else {
                ans += (long) cnt * (cnt + 1) / 2;
                cnt = 1;
                pre = val;
            }
        }
        ans += (long) cnt * (cnt + 1) / 2;
        return (int) (ans % MOD);
    }

    /**
     * 1760. 袋子里最少数目的球
     *
     * @param nums          一个整数数组 nums
     * @param maxOperations 一个整数 maxOperations
     * @return 返回进行上述操作后的最小开销
     */
    @Override
    public int minimumSize(int[] nums, int maxOperations) {
        int left = 1;
        int right = -1;
        if (Arrays.stream(nums).max().isPresent()) {
            right = Arrays.stream(nums).max().getAsInt();
        }
        int ans = 0;
        while (left <= right) {
            int y = left + (right - left) / 2;
            long ops = 0L;
            for (int num : nums) {
                ops += (num - 1) / y;
            }
            if (ops <= maxOperations) {
                ans = y;
                right = y - 1;
            } else {
                left = y + 1;
            }
        }
        return ans;
    }

    /**
     * 1763. 最长的美好子字符串
     *
     * @param s 一个字符串 s
     * @return 返回 s 最长的美好子字符串。如果有多个答案，请你返回最早出现的一个。
     * 如果不存在美好子字符串，请你返回一个空字符串
     */
    @Override
    public String longestNiceSubstring(String s) {
        int len = 0;
        int start = 0;
        int length = s.length();
        for (int size = length; size > 0; size--) {
            for (int i = 0; i + size <= length; i++) {
                int lower = 0;
                int upper = 0;
                String substring = s.substring(i, i + size);
                for (char c : substring.toCharArray()) {
                    if (Character.isUpperCase(c)) {
                        upper |= 1 << (c - 'A');
                    } else {
                        lower |= 1 << (c - 'a');
                    }
                }
                if (lower == upper && size > len) {
                    start = i;
                    len = size;
                }
            }
        }
        return s.substring(start, start + len);
    }

    /**
     * 1769. 移动所有球到每个盒子所需的最小操作数
     *
     * @param boxes 给你一个长度为 n 的二进制字符串 boxes
     * @return 返回一个长度为 n 的数组
     */
    @Override
    public int[] minOperations(String boxes) {
        int length = boxes.length();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            if (boxes.charAt(i) == '1') {
                list.add(i);
            }
        }
        int[] ans = new int[length];
        for (int i = 0; i < length; i++) {
            for (Integer integer : list) {
                ans[i] += Math.abs(integer - i);
            }
        }
        return ans;
    }

    /**
     * 1773. 统计匹配检索规则的物品数量
     *
     * @param items     items[i] = [type_i, color_i, name_i] ，描述第 i 件物品的类型、颜色以及名称。
     * @param ruleKey   ruleKey 和 ruleValue 表示的检索规则。
     * @param ruleValue ruleKey 和 ruleValue 表示的检索规则。
     * @return 匹配检索规则的物品数量
     */
    @Override
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int column = ruleKey.equals("type") ? 0 : ruleKey.equals("name") ? 2 : 1;
        int ans = 0;
        for (List<String> item : items) {
            ans += item.get(column).equals(ruleValue) ? 1 : 0;
        }
        return ans;
    }

    /**
     * 1775. 通过最少操作次数使数组的和相等
     *
     * @param nums1 给你两个长度可能不等的整数数组 nums1 和 nums2
     * @param nums2 给你两个长度可能不等的整数数组 nums1 和 nums2
     * @return 返回使 nums1 中所有数的和与 nums2 中所有数的和相等的最少操作次数
     */
    @Override
    public int minOperations(int[] nums1, int[] nums2) {
        if (nums1.length * 6 < nums2.length || nums2.length * 6 < nums1.length) {
            return -1;
        }
        int diff = 0;
        for (int i : nums1) {
            diff -= i;
        }
        for (int i : nums2) {
            diff += i;
        }
        if (diff < 0) {
            return minOperations(nums2, nums1);
        }
        int[] cnt = new int[6];
        for (int i : nums1) {
            cnt[6 - i]++;
        }
        for (int i : nums2) {
            cnt[i - 1]++;
        }
        int ans = 0;
        for (int i = 5; i >= 0; i--) {
            if (cnt[i] * i >= diff) {
                return ans + (diff + i - 1) / i;
            }
            ans += cnt[i];
            diff -= cnt[i] * i;
        }
        return -1;
    }

    /**
     * 1779. 找到最近的有相同 X 或 Y 坐标的点
     *
     * @param x      给你两个整数 x 和 y ，表示一个坐标
     * @param y      给你两个整数 x 和 y ，表示一个坐标
     * @param points 在同一个坐标系下给你一个数组 points
     * @return 请返回距离你当前位置曼哈顿距离最近的有效点的下标(下标从 0 开始)
     */
    @Override
    public int nearestValidPoint(int x, int y, int[][] points) {
        int ans = -1;
        int min = 10000;
        int length = points.length;
        for (int i = 0; i < length; i++) {
            if (points[i][0] == x) {
                int val = Math.abs(points[i][1] - y);
                if (min > val) {
                    min = val;
                    ans = i;
                }
            } else if (points[i][1] == y) {
                int val = Math.abs(points[i][0] - x);
                if (min > val) {
                    min = val;
                    ans = i;
                }
            }
        }
        return ans;
    }

    /**
     * 1780. 判断一个数字是否可以表示成三的幂的和
     *
     * @param n 给你一个整数 n
     * @return 如果可以将 n 表示成若干个不同的三的幂之和，返回 true ，否则返回 false
     */
    @Override
    public boolean checkPowersOfThree(int n) {
        while (n > 0) {
            if (n % 3 == 2) {
                return false;
            }
            n /= 3;
        }
        return true;
    }

    /**
     * 1781. 所有子字符串美丽值之和
     *
     * @param s 一个字符串 s
     * @return 返回它所有子字符串的 美丽值 之和
     */
    @Override
    public int beautySum(String s) {
        int ans = 0;
        int length = s.length();
        for (int i = 0; i < length - 1; i++) {
            int[] chars = new int[26];
            for (int j = i; j < length; j++) {
                ++chars[s.charAt(j) - 'a'];
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;
                for (int val : chars) {
                    if (val > 0) {
                        max = Math.max(max, val);
                        min = Math.min(min, val);
                    }
                }
                ans += max - min;
            }
        }
        return ans;
    }

    /**
     * 1785. 构成特定和需要添加的最少元素
     *
     * @param nums  一个整数数组 nums
     * @param limit 两个整数 limit 与 goal
     * @param goal  两个整数 limit 与 goal
     * @return 返回使数组元素总和等于 goal 所需要向数组中添加的最少元素数量
     */
    @Override
    public int minElements(int[] nums, int limit, int goal) {
        long sum = -goal;
        for (int num : nums) {
            sum += num;
        }
        return (int) ((Math.abs(sum) + limit - 1) / limit);
    }

    @Override
    public int getMaximumConsecutive(int[] coins) {
        int answer = 1;
        Arrays.sort(coins);
        for (int coin : coins) {
            if (coin > answer) {
                break;
            }
            answer += coin;
        }
        return answer;
    }
}
