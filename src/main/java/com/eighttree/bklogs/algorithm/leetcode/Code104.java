package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.cn/problems/maximum-depth-of-binary-tree/">二叉树的最大深度</a>
 *
 * @author zhangzihang
 * @since 2024-06-27 10:05
 */
public class Code104 {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(maxDepth(root.left), maxDepth(root.right)) + 1;
    }

    public static void main(String[] args) {
        TreeNode root = TreeNode.createTree(Arrays.asList(3, 9, 20, null, null, 15, 7));
        System.out.println(new Code104().maxDepth(root));
    }
}
