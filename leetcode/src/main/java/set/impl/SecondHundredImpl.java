package set.impl;

import set.SecondHundred;
import utils.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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
}
