package com.eighttree.bklogs.algorithm.od.simulated.three;

/**
 * "100 game"游戏
 *
 * @author zhangzihang
 * @since 2024-06-30 23:33
 */
public class Code003 {
    public static void main(String[] args) {
        int maxChoosableInteger = 10;
        int desiredTotal = 11;
        if (maxChoosableInteger > desiredTotal) {
            System.out.println("true");
        } else if (((1 + maxChoosableInteger) * maxChoosableInteger) / 2 < desiredTotal) {
            System.out.println("false");
        }
    }
}
