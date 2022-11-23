import utils.Node;
import utils.TreeNode;

import java.util.List;

/**
 * ISolution
 *
 * @author xinyuxinyuan
 * @since 2022/11/2
 */
interface ISolution {

    /**
     * 10. 正则表达式匹配
     *
     * @param s 目标字符串
     * @param p 匹配模式
     * @return 匹配结果
     */
    boolean isMatch(String s, String p);

    /**
     * 32. 最长有效括号
     *
     * @param s 给你一个只包含 '(' 和 ')' 的字符串s
     * @return 返回最长有效（格式正确且连续）括号子串的长度
     */
    int longestValidParentheses(String s);

    /**
     * 108. 将有序数组转换为二叉搜索树
     *
     * @param nums Given an integer array nums where the elements are sorted in ascending order
     * @return A height-balanced binary search tree
     */
    TreeNode sortedArrayToBst(int[] nums);

    /**
     * 111. 二叉树的最小深度 easy
     *
     * @param root 入参
     * @return 最小深度
     */
    int minDepth(TreeNode root);

    /**
     * 112. 路径总和
     *
     * @param root      入参根节点
     * @param targetSum 总和
     * @return 是否存在
     */
    boolean hasPathSum(TreeNode root, int targetSum);

    /**
     * 135. 分发糖果
     *
     * @param ratings A rating value given in the integer array
     * @return The minimum number of candies you need to have to distribute the candies to the children
     */
    int candy(int[] ratings);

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
    int singleNumber(int[] nums);

    /**
     * 144. 二叉树的前序遍历
     * 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
     *
     * @param root The root of a binary tree
     * @return The preorder traversal of its nodes' values
     */
    List<Integer> preorderTraversal(TreeNode root);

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
    List<Integer> postorderTraversal(TreeNode root);

    /**
     * 169. 多数元素
     *
     * @param nums Given an array of size n
     * @return The majority element
     */
    int majorityElement(int[] nums);

    /**
     * 172. 阶乘后的零
     *
     * @param n n!的 n 值
     * @return 结果中尾随零的数量
     */
    int trailingZeroes(int n);

    /**
     * 187. 重复的DNA序列
     *
     * @param s a series of DNA
     * @return subsequences of the string of 's'
     */
    List<String> findRepeatedDnaSequences(String s);

    /**
     * 191. 位1的个数
     *
     * @param n An unsigned integer
     * @return The number of '1' bit
     */
    int hammingWeight(int n);

    /**
     * 201. 数字范围按位与
     *
     * @param left  An integer
     * @param right An integer
     * @return The bitwise AND of all numbers in this range, inclusive.
     */
    int rangeBitwiseAnd(int left, int right);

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

    /**
     * 532. 数组中的 k-diff 数对
     *
     * @param nums nums
     * @param k    k
     * @return return the number of unique k-diff pairs in the array.
     */
    int findPairs(int[] nums, int k);

    /**
     * 605. 种花问题
     *
     * @param flowerbed flowerbed
     * @param n         n
     * @return return if n new flowers can be planted in the flowerbed without violating the no-adjacent-flowers rule.
     */
    boolean canPlaceFlowers(int[] flowerbed, int n);

    /**
     * 658. 找到 K 个最接近的元素
     *
     * @param arr arr
     * @param k   k
     * @param x   x
     * @return return the k the closest integers to x in the array.
     */
    List<Integer> findClosestElements(int[] arr, int k, int x);

    /**
     * 661. 图片平滑器 easy
     *
     * @param img 图片二维数组的表示方式
     * @return 平滑结果
     */
    int[][] imageSmoother(int[][] img);

    /**
     * 680. 验证回文字符串 Ⅱ
     *
     * @param s s
     * @return return true if the s can be palindrome after deleting at most one character from it.
     */
    boolean validPalindrome(String s);

    /**
     * 682. 棒球比赛
     *
     * @param ops The list of operations recorded
     * @return The sum of score
     */
    int calPoints(String[] ops);

    /**
     * 693. 交替位二进制数
     *
     * @param n a positive integer given
     * @return true or false
     */
    boolean hasAlternatingBits(int n);

    /**
     * 699. 掉落的方块
     *
     * @param positions Given a 2D integer array positions
     * @return Return an integer array answer where ans[i] represents the height described above after dropping the ith
     * square.
     */
    List<Integer> fallingSquares(int[][] positions);

    /**
     * 775. 全局倒置与局部倒置
     *
     * @param nums 给你一个长度为 n 的整数数组 nums
     * @return 当数组 nums 中全局倒置的数量等于局部倒置的数量时，返回 true ；否则，返回 false
     */
    boolean isIdealPermutation(int[] nums);

    /**
     * 790. 多米诺和托米诺平铺
     *
     * @param n 给定整数 n
     * @return 返回可以平铺 2 x n 的面板的方法的数量。对 1000000007 取模
     */
    int numTilings(int n);

    /**
     * 791. 自定义字符串排序
     *
     * @param order 给定两个字符串 order 和 s
     * @param s     给定两个字符串 order 和 s
     * @return 返回满足这个性质的 s 的任意排列
     */
    String customSortString(String order, String s);

    /**
     * 792. 匹配子序列的单词数
     *
     * @param s     给定字符串 s
     * @param words 给定字符串数组 words
     * @return 返回 words[i] 中是s的子序列的单词个数
     */
    int numMatchingSubseq(String s, String[] words);

    /**
     * 719. 找出第 K 小的数对距离
     *
     * @param nums nums
     * @param k    k
     * @return return the kth smallest distance among all the pairs nums[i] and nums[j] where 0 <= i < j < nums.length.
     */
    int smallestDistancePair(int[] nums, int k);

    /**
     * 728. 自除数
     *
     * @param left  start number
     * @param right end number
     * @return All self divisor
     */
    List<Integer> selfDividingNumbers(int left, int right);

    /**
     * 744. 寻找比目标字母大的最小字母
     *
     * @param letters A sorted list of character
     * @param target  a target character
     * @return The smallest character in the array that is larger than target
     */
    char nextGreatestLetter(char[] letters, char target);

    /**
     * 754. 到达终点数字
     *
     * @param target 在一根无限长的数轴上, 你站在 0 的位置, 终点在target的位置
     * @return 返回到达目标所需的最小移动次数
     */
    int reachNumber(int target);

    /**
     * 762. 二进制表示中质数个计算置位
     *
     * @param left  One integer
     * @param right One integer
     * @return return the count of numbers having a prime number of set bits
     */
    int countPrimeSetBits(int left, int right);

    /**
     * 796. 旋转字符串
     *
     * @param s    The String s
     * @param goal The String goal
     * @return if and only if s can become goal after some number of shifts on s.
     */
    boolean rotateString(String s, String goal);

    /**
     * 799. 香槟塔
     *
     * @param poured      倾倒香槟总杯数
     * @param query_row   行数
     * @param query_glass 杯子的位置数
     * @return 返回第 i 行 j 个玻璃杯所盛放的香槟占玻璃杯容积的比例（ i 和 j 都从0开始）。
     */
    double champagneTower(int poured, int query_row, int query_glass);

    /**
     * 804. 唯一摩尔斯密码词
     *
     * @param words Given an array of strings
     * @return The number of different transformations among all words we have
     */
    int uniqueMorseRepresentations(String[] words);

    /**
     * 805. 数组的均值分割
     *
     * @param nums 给定你一个整数数组 nums
     * @return 要将 nums 数组中的每个元素移动到 A 数组 或者 B 数组中，
     * 使得 A 数组和 B 数组不为空，average(A) == average(B) 。
     * 如果可以完成则返回true ，否则返回 false  。
     */
    boolean splitArraySameAverage(int[] nums);

    /**
     * 808. 分汤
     *
     * @param n 有 A 和 B 两种类型 的汤。一开始每种类型的汤有 n 毫升
     * @return 需要返回的值： 汤A 先分配完的概率 +  汤A和汤B 同时分配完的概率 / 2。
     */
    double soupServings(int n);

    /**
     * 812. 最大三角形面积
     *
     * @param points Given an array of points on the X-Y plane points
     * @return return the area of the largest triangle that can be formed by any three different points
     */
    double largestTriangleArea(int[][] points);

    /**
     * 816. 模糊坐标
     *
     * @param s 一个字符串S
     * @return 返回所有可能的原始字符串到一个列表中
     */
    List<String> ambiguousCoordinates(String s);

    /**
     * 856. 括号的分数
     *
     * @param s 给定一个平衡括号字符串 S
     * @return 返回该字符串的分数
     */
    int scoreOfParentheses(String s);

    /**
     * 875. 爱吃香蕉的珂珂
     *
     * @param piles piles
     * @param h     hours
     * @return Return the minimum integer k such that she can eat all the bananas within h hours.
     */
    int minEatingSpeed(int[] piles, int h);

    /**
     * 878. 第 N 个神奇数字
     *
     * @param n 给定三个整数 n , a , b
     * @param a 给定三个整数 n , a , b
     * @param b 给定三个整数 n , a , b
     * @return 返回第 n 个神奇的数字。因为答案可能很大，所以返回答案对 1000000007 取模后的值
     */
    int nthMagicalNumber(int n, int a, int b);

    /**
     * 890. 查找和替换模式
     *
     * @param words   words
     * @param pattern pattern
     * @return return a list of words[i] that match pattern.
     */
    List<String> findAndReplacePattern(String[] words, String pattern);

    /**
     * 891. 子序列宽度之和
     *
     * @param nums 给你一个整数数组 nums
     * @return 返回 nums 的所有非空 子序列 的 宽度之和
     */
    int sumSubseqWidths(int[] nums);

    /**
     * 929. 独特的电子邮件地址
     *
     * @param emails emails
     * @return return the number of different addresses that actually receive mails.
     */
    int numUniqueEmails(String[] emails);

    /**
     * 953. 验证外星语词典
     *
     * @param words Given a sequence of words written in the alien language
     * @param order the order of the alphabet
     * @return return true if and only if the given words are sorted lexicographically in this alien language
     */
    boolean isAlienSorted(String[] words, String order);

    /**
     * 961. 在长度 2N 的数组中找出重复 N 次的元素
     *
     * @param nums nums
     * @return Return the element that is repeated n times.
     */
    int repeatedNTimes(int[] nums);

    /**
     * 965. 单值二叉树
     *
     * @param root Given the root of a binary tree
     * @return return true if the given tree is uni-valued, or false otherwise.
     */
    boolean isUnivalTree(TreeNode root);

    /**
     * 1021. 删除最外层的括号
     *
     * @param s String s
     * @return Return s after removing the outermost parentheses of every primitive string in the primitive decomposition of s.
     */
    String removeOuterParentheses(String s);

    /**
     * 1037. 有效的回旋镖
     *
     * @param points points
     * @return return true if these points are a boomerang.
     */
    boolean isBoomerang(int[][] points);

    /**
     * 1051. 高度检查器
     *
     * @param heights heights
     * @return Return the number of indices where heights[i] != expected[i].
     */
    int heightChecker(int[] heights);

    /**
     * 1106. 解析布尔表达式
     *
     * @param expression 给你一个以字符串形式表述的布尔表达式（boolean） expression
     * @return 返回该式的运算结果
     */
    boolean parseBoolExpr(String expression);

    /**
     * 1305. 两棵二叉搜索树中的所有元素
     *
     * @param root1 The binary sorted tree
     * @param root2 The binary sorted tree
     * @return A list containing all the integers from both trees sorted in ascending order
     */
    List<Integer> getAllElements(TreeNode root1, TreeNode root2);

    /**
     * 1620. 网络信号最好的坐标
     *
     * @param towers 数组  towers  中包含一些网络信号塔
     * @param radius 整数 radius 表示一个塔 能到达 的 最远距离
     * @return 返回数组 [x, y], 表示信号强度最大的整数坐标点 (x, y). 如果有多个坐标网络信号一样大，请你返回字典序最小的非负坐标
     */
    int[] bestCoordinate(int[][] towers, int radius);

    /**
     * 1662. 检查两个字符串数组是否相等
     *
     * @param word1 给你两个字符串数组 word1
     * @param word2 给你两个字符串数组 word2
     * @return 返回两个数组表示的字符串是否相同
     */
    boolean arrayStringsAreEqual(String[] word1, String[] word2);

    /**
     * 1668. 最大重复子字符串
     *
     * @param sequence 给你一个字符串 sequence
     * @param word     如果字符串 word 连续重复 k 次形成的字符串是 sequence 的一个子字符串,那么单词 word 的 重复值为 k
     * @return 返回最大重复值 k
     */
    int maxRepeating(String sequence, String word);

    /**
     * 1672. 最富有客户的资产总量
     *
     * @param accounts Given an m x n integer grid accounts
     * @return The wealth that the richest customer has
     */
    int maximumWealth(int[][] accounts);

    /**
     * 1678. 设计 Goal 解析器
     *
     * @param command 给你字符串 command
     * @return 返回 Goal 解析器对 command 的解释结果
     */
    String interpret(String command);

    /**
     * 1684. 统计一致字符串的数目
     *
     * @param allowed 一个由不同字符组成的字符串 allowed
     * @param words   一个字符串数组 words
     * @return 返回 words 数组中一致字符串的数目
     */
    int countConsistentStrings(String allowed, String[] words);

    /**
     * 1704. 判断字符串的两半是否相似
     *
     * @param s 给你一个偶数长度的字符串 s。将其拆分成长度相同的两半，前一半为 a ，后一半为 b
     * @return 如果 a 和 b 相似，返回 true ；否则，返回 false
     */
    boolean halvesAreAlike(String s);

    /**
     * 1710. 卡车上的最大单元数
     *
     * @param boxTypes  给你一个二维数组 boxTypes ，
     *                  其中 boxTypes[i] = [numberOfBoxes[i], numberOfUnitsPerBoxi]
     * @param truckSize 整数 truckSize 表示卡车上可以装载 箱子 的 最大数量
     * @return 返回卡车可以装载单元的最大总数
     */
    int maximumUnits(int[][] boxTypes, int truckSize);

    /**
     * 1732. 找到最高海拔
     *
     * @param gain 给你一个长度为 n 的整数数组 gain ，其中 gain[i] 是点 i 和点 i + 1
     *             的净海拔高度差（0 <= i < n）
     * @return 返回最高点的海拔
     */
    int largestAltitude(int[] gain);

    /**
     * 1742. 盒子中小球的最大数量
     *
     * @param lowLimit  给你一个整数 lowLimit
     * @param highLimit 给你一个整数 highLimit
     * @return 返回放有最多小球的盒子中的小球数量
     */
    int countBalls(int lowLimit, int highLimit);

    /**
     * 1773. 统计匹配检索规则的物品数量
     *
     * @param items     items[i] = [type_i, color_i, name_i] ，描述第 i 件物品的类型、颜色以及名称。
     * @param ruleKey   ruleKey 和 ruleValue 表示的检索规则。
     * @param ruleValue ruleKey 和 ruleValue 表示的检索规则。
     * @return 匹配检索规则的物品数量
     */
    int countMatches(List<List<String>> items, String ruleKey, String ruleValue);

    /**
     * 1823. 找出游戏的获胜者
     *
     * @param n The number of partners
     * @param k Count the next k friends in the clockwise direction
     * @return The winner of the game
     */
    int findTheWinner(int n, int k);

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
}
