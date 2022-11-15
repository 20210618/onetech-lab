package set;

import utils.TreeNode;

import java.util.List;

/**
 * set.OneHundredth
 *
 * @author XinYuXinYuan
 * @since 2022/11/15 21:31
 */
public interface FirstHundred {
    /**
     * 1. 两数之和
     *
     * @param nums   给定一个整数数组 nums
     * @param target 给定一个整数目标值 target
     * @return 返回该数组中和为目标值 target 的那两个整数，并返回它们的数组下标。
     */
    int[] twoSum(int[] nums, int target);

    /**
     * 15. 三数之和
     *
     * @param nums Given an integer array nums
     * @return All the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j !=k, and nums[i] +
     * nums[j] + nums[k] == 0.
     */
    List<List<Integer>> threeSum(int[] nums);

    /**
     * 16. 最接近的三数之和
     *
     * @param nums   Given an integer array nums of length n
     * @param target An integer
     * @return The sum of the three integer
     */
    int threeSumClosest(int[] nums, int target);

    /**
     * 18. 四数之和
     *
     * @param nums   An array of n integers nums
     * @param target A target value
     * @return Non-repeated quadruples that meet conditions
     */
    List<List<Integer>> fourSum(int[] nums, int target);

    /**
     * 45. 跳跃游戏 II
     *
     * @param nums An integer array nums
     * @return The least time of jump
     */
    int jump(int[] nums);

    /**
     * 55. 跳跃游戏
     *
     * @param nums A integer nums
     * @return if you can reach the last index return true, or false otherwise.
     */
    boolean canJump(int[] nums);

    /**
     * 67. 二进制求和
     *
     * @param a One of the binary String
     * @param b One of the binary String
     * @return The sum of two binary String
     */
    String addBinary(String a, String b);

    /**
     * 94. 二叉树的中序遍历
     *
     * @param root The root node of a binary tree
     * @return The result of the middle order traversal
     */
    List<Integer> inorderTraversal(TreeNode root);
}
