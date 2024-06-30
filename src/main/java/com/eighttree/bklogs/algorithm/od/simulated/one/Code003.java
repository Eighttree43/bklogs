package com.eighttree.bklogs.algorithm.od.simulated.one;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 最短路径和
 *
 * @author zhangzihang
 * @since 2024-06-30 16:11
 */
public class Code003 {

    private Map<String, Integer> map = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] mn = sc.nextLine().split(" ");
        int m = Integer.parseInt(mn[0]);
        int n = Integer.parseInt(mn[1]);
        int[][] grid = new int[n][m];

        for (int i = 0; i < n; i++) {
            String s = sc.nextLine();
            String[] arr = s.split(" ");
            for (int j = 0; j < arr.length; j++) {
                grid[i][j] = Integer.parseInt(arr[j]);
            }
        }
        Code003 code003 = new Code003();
        System.out.println(code003.dfs(grid, grid.length - 1, grid[0].length - 1));
    }

    private int dfs(int[][] grid, int row, int col) {
        if (map.containsKey(row + "," + col)) {
            return map.get(row + "," + col);
        }
        int one = grid[row][col], two = grid[row][col];
        if (row > 0 && col > 0) {
            one += dfs(grid, row - 1, col);
            two += dfs(grid, row, col - 1);
        } else if (row > 0) {
            one = two += dfs(grid, row - 1, col);
        } else if (col > 0) {
            one = two += dfs(grid, row, col - 1);
        }
        int min = Math.min(one, two);
        map.put(row + "," + col, min);
        return min;
    }
}
