package com.eighttree.bklogs.algorithm.leetcode;


/**
 * <a href="https://leetcode.cn/problems/smallest-integer-divisible-by-k/">可被K整除的最小整数</a>
 *
 * @author Eighttree
 * @since 2023/5/10 9:22
 */
public class Code1015 {
    /**
     * 给定正整数k，你需要找出可以被k整除的、仅包含数字1的最小正整数n的长度。
     *
     * @param k 正整数 1 <= k <= 10^5
     * @return 返回n的长度。如果不存在这样的n，就返回-1。
     */
    public int smallestRepunitDivByK(int k) {
        // 若 k 能被 2 或 5 整除，则无解，返回 -1
        if (k % 2 == 0 || k % 5 == 0) {
            return -1;
        }
        // 初始化余数为 1，表示一个数的最低位是 1
        int resid = 1 % k, len = 1;
        // 若余数不为 0，继续迭代
        while (resid != 0) {
            // 计算下一个数的余数，下一个数在当前余数后加一个 1
            resid = (resid * 10 + 1) % k;
            len++;
        }
        // 返回数字 1 的最小重复次数
        return len;
    }

    public static void main(String[] args) {
        Code1015 code1015 = new Code1015();
        System.out.println(code1015.smallestRepunitDivByK(23));
    }
}
