package com.eighttree.bklogs.dome;

import cn.hutool.core.util.RandomUtil;

/**
 * Dome004
 *
 * @author zhangzihang
 * @since 2024-11-19 11:34
 */
public class Dome005 {
    public static void main(String[] args) {
        dice(2, 1, 20);
    }

    public static void dice(int num, int min, int max) {
        int[] arr = new int[num];
        for (int i = 0; i < num; i++) {
            arr[i] = RandomUtil.randomInt(min, max + 1);
        }
        StringBuilder s = new StringBuilder();
        s.append("投掷");
        s.append(num);
        s.append("个骰子，结果为");
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                s.append(arr[i]).append("=");
            } else {
                s.append(arr[i]).append("+");
            }
            sum += arr[i];
        }
        System.out.println(s + String.valueOf(sum));
    }
}
