/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.set.impl;

import cn.leetcode.set.SecondHundred;
import cn.leetcode.utils.CommonUtils;
import cn.leetcode.utils.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

/**
 * set.impl.TwoHundredthImpl
 *
 * @author XinYuXinYuan
 * @since 2022/11/15 21:41
 */
public class SecondHundredImpl implements SecondHundred {
    /**
     * 101. 对称二叉树 easy
     *
     * @param root 入参
     * @return 是否为对称二叉树
     */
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

    /**
     * 102. 二叉树的层序遍历
     *
     * @param root 根节点
     * @return 其节点值的层序遍历
     */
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

    /**
     * 108. 将有序数组转换为二叉搜索树
     *
     * @param nums Given an integer array nums where the elements are sorted in ascending order
     * @return A height-balanced binary search tree
     */
    @Override
    public TreeNode sortedArrayToBst(int[] nums) {
        return CommonUtils.arrayToBstDfs(nums, 0, nums.length - 1);
    }

    /**
     * 111. 二叉树的最小深度 easy
     *
     * @param root 入参
     * @return 最小深度
     */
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

    /**
     * 112. 路径总和
     *
     * @param root      入参根节点
     * @param targetSum 总和
     * @return 是否存在
     */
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

    /**
     * 135. 分发糖果
     *
     * @param ratings A rating value given in the integer array
     * @return The minimum number of candies you need to have to distribute the candies to the children
     */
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

    /**
     * 137. 只出现一次的数字
     *
     * @param nums Given a non-empty array of integer <strong><i>nums</i></strong>
     * @return The single element
     */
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

    /**
     * 144. 二叉树的前序遍历
     * 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
     *
     * @param root The root of a binary tree
     * @return The preorder traversal of its nodes' values
     */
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

    /**
     * 145. 二叉树的后序遍历
     * 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
     *
     * @param root The root of a binary tree
     * @return the postorder traversal of its nodes' values
     */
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

    /**
     * 169. 多数元素
     *
     * @param nums Given an array of size n
     * @return The majority element
     */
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

    /**
     * 172. 阶乘后的零
     *
     * @param n n!的 n 值
     * @return 结果中尾随零的数量
     */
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

    /**
     * 187. 重复的DNA序列
     *
     * @param s a series of DNA
     * @return subsequences of the string of 's'
     */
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

    /**
     * 191. 位1的个数
     *
     * @param n An unsigned integer
     * @return The number of '1' bit
     */
    @Override
    public int hammingWeight(int n) {
        int sum = 0;
        while (n != 0) {
            n &= (n - 1);
            sum++;
        }
        return sum;
    }
}
