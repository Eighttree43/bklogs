package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/consecutive-numbers-sum/">连续整数求和</a>
 *
 * @author zhangzihang
 * @since 2024-06-27 14:23
 */
public class Code829 {
    public int consecutiveNumbersSum(int n) {
        int cnt = 1;
        for (long k = 2; ; ++k) {
            long a = (2 * (long) n / k + 1 - k) / 2;
            if (a < 1) {
                break;
            }
            long s = (2 * a + k - 1) * k / 2;
            if (s == (long) n) {
                ++cnt;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        System.out.println(new Code829().consecutiveNumbersSum(104157626));
    }
}
