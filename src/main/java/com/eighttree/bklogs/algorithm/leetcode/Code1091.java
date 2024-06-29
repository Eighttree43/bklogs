package com.eighttree.bklogs.algorithm.leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * <a href="https://leetcode.cn/problems/shortest-path-in-binary-matrix/">二进制矩阵中的最短路径</a>
 *
 * @author Eighttree
 * @since 2023/5/26 15:05
 */
public class Code1091 {
    /**
     * 二进制矩阵中的畅通路径是一条从左上角单元格到右下角单元格的路径，该路径同时满足下述要求：
     * <p>
     * 路径途经的所有单元格都的值都是0。
     * <p>
     * 路径中所有相邻的单元格应当在8个方向之一上连通（即，相邻两单元之间彼此不同且共享一条边或者一个角）。
     * <p>
     * 畅通路径的长度是该路径途经的单元格总数
     *
     * @param grid | n==grid.length | n==grid[i].length | 1<=n<=100 | grid[i][j]为0或1
     * @return 返回矩阵中最短畅通路径的长度。如果不存在这样的路径，返回-1
     */
    public int shortestPathBinaryMatrix(int[][] grid) {
        if (grid[0][0] == 1) {
            return -1;
        }
        int n = grid.length;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        Queue<int[]> queue = new ArrayDeque<int[]>();
        queue.offer(new int[]{0, 0});
        dist[0][0] = 1;
        while (!queue.isEmpty()) {
            int[] arr = queue.poll();
            int x = arr[0], y = arr[1];
            if (x == n - 1 && y == n - 1) {
                return dist[x][y];
            }
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (x + dx < 0 || x + dx >= n || y + dy < 0 || y + dy >= n) { // 越界
                        continue;
                    }
                    if (grid[x + dx][y + dy] == 1 || dist[x + dx][y + dy] <= dist[x][y] + 1) { // 单元格值不为 0 或已被访问
                        continue;
                    }
                    dist[x + dx][y + dy] = dist[x][y] + 1;
                    queue.offer(new int[]{x + dx, y + dy});
                }
            }
        }
        return -1;
    }

}
