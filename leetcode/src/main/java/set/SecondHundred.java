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
}
