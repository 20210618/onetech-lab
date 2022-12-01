/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.utils;

import java.util.LinkedList;
import java.util.Queue;

/**
 * TreeNode
 *
 * @author xinyuxinyuan
 * @since 2022/5/22
 */
public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
        this.val = val;
    }

    /**
     * 用于二叉树转化为字符串的函数
     *
     * @param root 叉树的根节点
     * @return 形如[...]的字符串
     */
    public static String treeNodeToString(TreeNode root) {
        if (root == null) {
            return "[]";
        }

        StringBuilder output = new StringBuilder();
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        nodeQueue.add(root);
        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.remove();

            if (node == null) {
                output.append("null, ");
                continue;
            }

            output.append(node.val).append(", ");
            nodeQueue.add(node.left);
            nodeQueue.add(node.right);
        }
        return "[" + output.substring(0, output.length() - 2) + "]";
    }
}
