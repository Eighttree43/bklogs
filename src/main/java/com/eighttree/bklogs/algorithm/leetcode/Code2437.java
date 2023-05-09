package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/number-of-valid-clock-times/">有效时间的数目</a>
 *
 * @author Eighttree
 * @since 2023/5/9 11:05
 */
public class Code2437 {
    /**
     * 在字符串time中，被字符?替换掉的数位是未知的，被替换的数字可能是0到9中的任何一个。
     * <p>
     * 请你返回一个整数answer，将每一个?都用0到9中一个数字替换后，可以得到的有效时间的数目
     *
     * @param time 表示一个电子时钟当前的时间，格式为"hh:mm"。最早可能的时间是"00:00"，最晚可能的时间是"23:59"
     * @return 可以得到的有效时间的数目
     */
    public int countTime(String time) {
        char[] chars = time.toCharArray();
        int count = 1;
        if (chars[0] == '?' && chars[1] == '?') {
            count = count * 2;
            count = count * 10;
            count = count + 4;
        } else if (chars[0] == '?') {
            count = chars[1] >= '4' ? count * 2 : count * 3;
        } else if (chars[1] == '?') {
            count = chars[0] == '2' ? count + 3 : count * 10;
        }
        if (chars[3] == '?') {
            count = count * 6;
        }
        if (chars[4] == '?') {
            count = count * 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Code2437 code2437 = new Code2437();
        System.out.println(code2437.countTime("2?:??"));
    }
}
