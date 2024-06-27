package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/">节点与其祖先之间的最大差值</a>
 *
 * @author zhangzihang
 * @since 2024-06-25 17:16
 */
public class Code1026 {
    private int m = 0;

    public int maxAncestorDiff(TreeNode root) {
        dfs(root, root.val, root.val);
        return m;
    }

    public void dfs(TreeNode root, int min, int max) {
        if (root == null) {
            return;
        }
        m = Math.max(Math.max(Math.abs(root.val - min), Math.abs(root.val - max)), m);
        min = Math.min(min, root.val);
        max = Math.max(max, root.val);
        dfs(root.left, min, max);
        dfs(root.right, min, max);
    }

    public static void main(String[] args) {
        TreeNode root = TreeNode.createTree(Arrays.asList(1, null, 2, null, 0, 3));
        System.out.println(new Code1026().maxAncestorDiff(root));
    }
}
