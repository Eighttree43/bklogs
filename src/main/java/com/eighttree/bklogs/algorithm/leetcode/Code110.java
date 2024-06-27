package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.cn/problems/balanced-binary-tree/">平衡二叉树</a>
 *
 * @author zhangzihang
 * @since 2024-06-27 09:26
 */
public class Code110 {
    public boolean isBalanced(TreeNode root) {
        return dfs(root) != -1;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = dfs(root.left);
        if (left == -1) {
            return -1;
        }
        int right = dfs(root.right);
        if (right == -1) {
            return -1;
        }
        if (Math.abs(left - right) > 1) {
            return -1;
        } else {
            return Math.max(left, right) + 1;
        }
    }

    public static void main(String[] args) {
        TreeNode root = TreeNode.createTree(Arrays.asList(1, 2, 2, 3, 3, null, null, 4, 4));
        System.out.println(new Code110().isBalanced(root));
    }
}
