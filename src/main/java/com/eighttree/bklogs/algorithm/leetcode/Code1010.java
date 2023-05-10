package com.eighttree.bklogs.algorithm.leetcode;

import com.eighttree.bklogs.util.ArrayUtil;

/**
 * <a href="https://leetcode.cn/problems/pairs-of-songs-with-total-durations-divisible-by-60/">总持续时间可被60整除的歌曲</a>
 *
 * @author Eighttree
 * @since 2023/5/9 13:55
 */
public class Code1010 {
    /**
     * @param time 第i首歌曲的持续时间为time[i]秒
     * @return 返回其总持续时间（以秒为单位）可被60整除的歌曲对的数量。
     * 形式上，我们希望下标数字 i 和 j 满足  i < j 且有 (time[i] + time[j]) % 60 == 0
     */
    public int numPairsDivisibleBy60(int[] time) {
        int count = 0;
        int[] yus = new int[61];
        for (int t : time) {
            int yu = t % 60;
            count += yu == 0 ? yus[yu] : yus[60 - yu];
            yus[yu] += 1;
        }
        return count;
    }

    public static void main(String[] args) {
        Code1010 c = new Code1010();
        int num = c.numPairsDivisibleBy60(ArrayUtil.oneArray("[60,60,60]"));
        System.out.println(num);
    }
}
