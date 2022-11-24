/*
 * Copyright (c) 2022 心语心愿
 */

package set;

import utils.TreeNode;

import java.util.List;

/**
 * set.TwoHundredth
 *
 * @author XinYuXinYuan
 * @since 2022/11/15 21:40
 */
public interface SecondHundred {
    /**
     * 101. 对称二叉树 easy
     *
     * @param root 入参
     * @return 是否为对称二叉树
     */
    boolean isSymmetric(TreeNode root);

    /**
     * 102. 二叉树的层序遍历
     *
     * @param root 根节点
     * @return 其节点值的层序遍历
     */
    List<List<Integer>> levelOrder(TreeNode root);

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
}
