package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/climbing-stairs/">爬楼梯</a>
 *
 * @author zhangzihang
 * @since 2024-06-26 08:28
 */
public class Code70 {

    public int climbStairs(int n) {
        int a = 1, b = 1, sum;
        for (int i = 0; i < n - 1; i++) {
            sum = a + b;
            a = b;
            b = sum;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println(new Code70().climbStairs(44));
    }
}
