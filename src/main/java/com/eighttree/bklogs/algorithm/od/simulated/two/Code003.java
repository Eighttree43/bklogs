package com.eighttree.bklogs.algorithm.od.simulated.two;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

/**
 * 树的最大宽度
 *
 * @author zhangzihang
 * @since 2024-06-30 20:39
 */
public class Code003 {
    private static class TreeNode {
        Integer val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(Integer val) {
            this.val = val;
        }

        TreeNode(Integer val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

        public TreeNode init(Integer[] s) {
            if (s.length == 0) {
                return null;
            }
            TreeNode root = new TreeNode(s[0]);
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);
            int index = 1;
            while (!queue.isEmpty()) {
                TreeNode node = queue.poll();
                if (index < s.length && s[index] != null) {
                    node.left = new TreeNode(s[index]);
                    queue.add(node.left);
                }
                if (index + 1 < s.length && s[index + 1] != null) {
                    node.right = new TreeNode(s[index + 1]);
                    queue.add(node.right);
                }
                index += 2;
            }
            return root;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] s = sc.nextLine().split(" ");
        Integer[] input = new Integer[s.length];
        for (int i = 0; i < s.length; i++) {
            if ("null".equals(s[i])) {
                input[i] = null;
            }else {
                input[i] = Integer.parseInt(s[i]);
            }
        }
        sc.close();
        TreeNode root = new TreeNode().init(input);
        if (root == null) {
            System.out.println(0);
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        List<List<TreeNode>> all = new ArrayList<>();
        TreeNode begin = root;
        queue.add(root);
        List<TreeNode> row = new ArrayList<>();
        row.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node != null && node == begin) {
                all.add(row);
                row = new ArrayList<>();
                begin = null;
            }
            if (node == null && begin != null) {
                queue.add(null);
                queue.add(null);
                row.add(null);
                row.add(null);
            } else if (node != null) {
                queue.add(node.left);
                if (begin == null) {
                    begin = node.left;
                }
                row.add(node.left);
                queue.add(node.right);
                if (begin == null) {
                    begin = node.right;
                }
                row.add(node.right);
            }
        }
        int max = 0;
        for (List<TreeNode> list : all) {
            int b = 0, e = 0;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) != null) {
                    b = i;
                    break;
                }
            }
            for (int i = list.size() - 1; i >= 0; i--) {
                if (list.get(i) != null) {
                    e = i;
                    break;
                }
            }
            max = Math.max(max, e - b + 1);
        }
        System.out.println(max);
    }
}
