package com.eighttree.bklogs.algorithm.leetcode;

import java.util.Arrays;

/**
 * <a href="https://leetcode.cn/problems/min-cost-climbing-stairs/">使用最小花费爬楼梯</a>
 *
 * @author zhangzihang
 * @since 2024-06-26 08:58
 */
public class Code746 {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return dfs(n, cost, memo);
    }

    private int dfs(int i, int[] cost, int[] memo) {
        if (i <= 1) {
            return 0;
        }
        if (memo[i] != -1) {
            return memo[i];
        }
        int a1 = dfs(i - 1, cost, memo) + cost[i - 1];
        int a2 = dfs(i - 2, cost, memo) + cost[i - 2];
        memo[i] = Math.min(a1, a2);
        return memo[i];
    }

    public static void main(String[] args) {
        int[] nums = {10, 15, 20};
        System.out.println(new Code746().minCostClimbingStairs(nums));
    }
}
