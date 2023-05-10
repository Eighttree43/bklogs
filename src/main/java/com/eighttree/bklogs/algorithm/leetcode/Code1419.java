package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/minimum-number-of-frogs-croaking/">数青蛙</a>
 *
 * @author Eighttree
 * @since 2023/5/9 16:16
 */
public class Code1419 {

    /**
     * 给你一个字符串 croakOfFrogs，它表示不同青蛙发出的蛙鸣声（字符串 "croak" ）的组合。由于同一时间可以有多只青蛙呱呱作响，所以croakOfFrogs中会混合多个 “croak” 。
     *
     * @param croakOfFrogs 只有 'c', 'r', 'o', 'a' 或者 'k'
     * @return 所有蛙鸣所需不同青蛙的最少数目
     */
    public int minNumberOfFrogs(String croakOfFrogs) {
        int c = 0;
        int r = 0;
        int o = 0;
        int a = 0;
        int k = 0;
        int frog = 0;
        char[] chars = croakOfFrogs.toCharArray();
        for (char ch : chars) {
            if (ch == 'c') {
                c += 1;
            } else if (ch == 'r') {
                r += 1;
            } else if (ch == 'o') {
                o += 1;
            } else if (ch == 'a') {
                a += 1;
            } else if (ch == 'k') {
                k += 1;
            }
            frog = Math.max(c - k, frog);
            if (k > a || a > o || o > r || r > c) {
                return -1;
            }
        }
        if (c == r && r == o && o == a && a == k) {
            return frog;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        Code1419 c1419 = new Code1419();
        System.out.println(c1419.minNumberOfFrogs("crocakcroraoakk"));
    }
}
