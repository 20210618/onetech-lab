/*
 * Copyright (c) 2022 心语心愿
 */

package cn.leetcode.utils;

import com.eclipsesource.json.JsonArray;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Utils
 *
 * @author xinyuxinyuan
 * @since 2022/6/5
 */
public class CommonUtils {
    /**
     * 用于字符串转化为二叉树的函数
     *
     * @param input 形如[...]的输入参数
     * @return 返回二叉树的根节点
     */
    public static TreeNode stringToTreeNode(String input) {
        input = input.trim();
        input = input.substring(1, input.length() - 1);
        if (input.length() == 0) {
            return null;
        }

        String[] parts = input.split(",");
        String item = parts[0];
        TreeNode root = new TreeNode(Integer.parseInt(item));
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        nodeQueue.add(root);

        int index = 1;
        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.remove();
            if (index == parts.length) {
                break;
            }
            item = parts[index++];
            item = item.trim();
            if (!"null".equals(item)) {
                int leftNumber = Integer.parseInt(item);
                node.left = new TreeNode(leftNumber);
                nodeQueue.add(node.left);
            }
            if (index == parts.length) {
                break;
            }
            item = parts[index++];
            item = item.trim();
            if (!"null".equals(item)) {
                int rightNumber = Integer.parseInt(item);
                node.right = new TreeNode(rightNumber);
                nodeQueue.add(node.right);
            }
        }
        return root;
    }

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

    /**
     * 将形如"[...]"数组的字符串转化为int型数组
     *
     * @param input input
     * @return int[]
     */
    public static int[] stringToIntegerArray(String input) {
        input = input.trim();
        input = input.substring(1, input.length() - 1);
        if (input.length() == 0) {
            return new int[0];
        }

        String[] parts = input.split(",");
        int[] output = new int[parts.length];
        for (int index = 0; index < parts.length; index++) {
            String part = parts[index].trim();
            output[index] = Integer.parseInt(part);
        }
        return output;
    }

    public static int[][] stringToInt2dArray(String input) {
        JsonArray jsonArray = JsonArray.readFrom(input);
        if (jsonArray.size() == 0) {
            return new int[0][0];
        }

        int[][] arr = new int[jsonArray.size()][];
        for (int i = 0; i < arr.length; i++) {
            JsonArray cols = jsonArray.get(i).asArray();
            arr[i] = stringToIntegerArray(cols.toString());
        }
        return arr;
    }

    /**
     * 递归
     *
     * @param nums  nums
     * @param left  left
     * @param right right
     * @return 二叉树节点
     */
    public static TreeNode arrayToBstDfs(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }
        int mid = (left + right + 1) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = arrayToBstDfs(nums, left, mid - 1);
        root.right = arrayToBstDfs(nums, mid + 1, right);
        return root;
    }

    /**
     * 根据矩阵值确定移动方向
     *
     * @param grid Matrix
     * @param i    Row
     * @param j    Column
     * @return The direction of moving
     */
    public static int judgeEdge(int[][] grid, int i, int j) {
        int edge = 4;
        if (i - 1 >= 0 && grid[i - 1][j] == 1) {
            edge--;
        }
        if (i + 1 < grid.length && grid[i + 1][j] == 1) {
            edge--;
        }
        if (j - 1 >= 0 && grid[i][j - 1] == 1) {
            edge--;
        }
        if (j + 1 < grid[0].length && grid[i][j + 1] == 1) {
            edge--;
        }
        return edge;
    }

    /**
     * 获取吃完香蕉所需时间
     *
     * @param array The number of banana
     * @param speed Speed
     * @return Time
     */
    public static long getNeedTime(int[] array, int speed) {
        long time = 0;
        for (int val : array) {
            time += (val + 1) / speed;
        }
        return time;
    }
}
