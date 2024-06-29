package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * <a href="https://leetcode.cn/problems/minimum-depth-of-binary-tree/">二叉树的最小深度</a>
 *
 * @author zhangzihang
 * @since 2024-06-27 10:10
 */
public class Code111 {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> oldQueue = new LinkedList<>();
        Queue<TreeNode> newQueue = new LinkedList<>();
        if (root.left == null && root.right == null) {
            return 1;
        }
        if (root.left != null) {
            newQueue.add(root.left);
        }
        if (root.right != null) {
            newQueue.add(root.right);
        }
        int depth = 2;
        while (!newQueue.isEmpty()) {
            oldQueue.addAll(newQueue);
            newQueue.clear();
            while (!oldQueue.isEmpty()) {
                TreeNode node = oldQueue.poll();
                if (node.left == null && node.right == null) {
                    return depth;
                }
                if (node.left != null) {
                    newQueue.add(node.left);
                }
                if (node.right != null) {
                    newQueue.add(node.right);
                }
            }
            depth++;
        }
        return depth;
    }

    public static void main(String[] args) {
        TreeNode root = TreeNode.createTree(Arrays.asList(3, 9, 20, null, null, 15, 7));
        System.out.println(new Code111().minDepth(root));
    }
}
