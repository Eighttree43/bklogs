package com.eighttree.bklogs.algorithm.od.simulated.two;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 你是一个专业的小偷
 *
 * @author zhangzihang
 * @since 2024-06-30 20:20
 */
public class Code002 {
    private Map<Integer, Integer> map = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] s = sc.nextLine().split(" ");
        sc.close();
        int[] a = new int[s.length];
        for (int i = 0; i < a.length; i++) {
            a[i] = Integer.parseInt(s[i]);
        }
        System.out.println(new Code002().dfs(a, a.length - 1));
    }

    private int dfs(int[] a, int index) {
        if (map.containsKey(index)) {
            return map.get(index);
        }
        int one = 0;
        if (index - 2 >= 0) {
            one = dfs(a, index - 2) + a[index];
        } else {
            one = a[index];
        }
        int two = 0;
        if (index - 3 >= 0) {
            two = dfs(a, index - 3) + a[index - 1];
        } else if (index - 1 >= 0) {
            two = a[index - 1];
        }
        int max = Math.max(one, two);
        map.put(index, max);
        return max;
    }
}
