package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * <a href="https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/">节点与其祖先之间的最大差值</a>
 *
 * @author zhangzihang
 * @since 2024-06-25 17:16
 */
public class Code1026 {
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

        public static TreeNode createTree(List<Integer> nums) {
            Queue<TreeNode> tree = new LinkedList<>();
            TreeNode root = new TreeNode(nums.get(0));
            tree.add(root);
            int i = 1;
            while (!tree.isEmpty()) {
                TreeNode node = tree.poll();
                if (i < nums.size() && nums.get(i) != null) {
                    node.left = new TreeNode(nums.get(i));
                    tree.add(node.left);
                }
                if (i + 1 < nums.size() && nums.get(i + 1) != null) {
                    node.right = new TreeNode(nums.get(i + 1));
                    tree.add(node.right);
                }
                i += 2;
            }
            return root;
        }
    }

    private static int m = 0;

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
