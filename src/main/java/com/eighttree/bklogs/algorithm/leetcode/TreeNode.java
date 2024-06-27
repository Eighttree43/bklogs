package com.eighttree.bklogs.algorithm.leetcode;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * TreeNode
 *
 * @author zhangzihang
 * @since 2024-06-27 09:27
 */
public class TreeNode {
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
