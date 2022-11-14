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
class Solution implements ISolution {
    @Override
    public boolean isMatch(String s, String p) {
        // todo
        return false;
    }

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

    @Override
    public int longestValidParentheses(String s) {
        //TODO
        return 0;
    }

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

    @Override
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

    @Override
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

    @Override
    public TreeNode sortedArrayToBst(int[] nums) {
        return CommonUtils.arrayToBstDfs(nums, 0, nums.length - 1);
    }

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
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

    @Override
    public int trailingZeroes(int n) {
        int sum = 0;
        for (int i = 5; i <= n; i += 5) {
            for (int j = i; j % 5 == 0; j /= 5) {
                sum++;
            }
        }
        return sum;
    }

    @Override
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

    @Override
    public int hammingWeight(int n) {
        int sum = 0;
        while (n != 0) {
            n &= (n - 1);
            sum++;
        }
        return sum;
    }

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

    @Override
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (1 << 30) % n == 0;
    }

    @Override
    public int missingNumber(int[] nums) {
        int ans = 0;
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            ans = ans ^ nums[i] ^ i;
        }
        return ans ^ length;
    }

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

    @Override
    public int minMutation(String start, String end, String[] bank) {
        // TODO
        return 0;
    }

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

    @Override
    public TreeNode deleteNode(TreeNode root, int key) {
        // TODO
        return null;
    }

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

    @Override
    public boolean repeatedSubstringPattern(String s) {
        int length = s.length();
        for (int i = 1; i < length; i++) {
            if (length % i == 0 && s.substring(0, i).repeat(length / i).equals(s)) {
                return true;
            }
        }
        // return false;
        return (s + s).indexOf(s, 1) != s.length();
    }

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

    @Override
    public boolean makesquare(int[] matchsticks) {
        // TODO
        return false;
    }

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

    @Override
    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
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

    @Override
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int column = ruleKey.equals("type") ? 0 : ruleKey.equals("name") ? 2 : 1;
        int ans = 0;
        for (List<String> item : items) {
            ans += item.get(column).equals(ruleValue) ? 1 : 0;
        }
        return ans;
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

}
