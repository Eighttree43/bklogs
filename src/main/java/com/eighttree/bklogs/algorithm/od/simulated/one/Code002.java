package com.eighttree.bklogs.algorithm.od.simulated.one;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 无重复字符的最长子串
 *
 * @author zhangzihang
 * @since 2024-06-30 15:52
 */
public class Code002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        sc.close();
        char[] chars = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        int max = 0;
        int left = 0;
        for (int i = 0; i < chars.length; i++) {
            if (map.containsKey(chars[i])) {
                int index = map.get(chars[i]);
                max = Math.max(max, map.size());
                for (int j = left; j <= index; j++) {
                    map.remove(chars[j]);
                }
                left = index + 1;
            }
            map.put(chars[i], i);
        }
        System.out.println(Math.max(max, map.size()));
    }
}
