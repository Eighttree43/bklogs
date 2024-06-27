package com.eighttree.bklogs.algorithm.od;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 围棋的气
 *
 * @author zhangzihang
 * @since 2024-06-27 11:52
 */
public class Code002 {
    public static String theQiOfGo(int[][] a) {
        Set<List<Integer>> heiQi = new HashSet<>();
        Set<List<Integer>> baiQi = new HashSet<>();
        for (int i = 0; i < a[0].length; i += 2) {
            int hX = a[0][i];
            int hY = a[0][i + 1];
            initQi(hX, hY, heiQi);
            int bX = a[1][i];
            int bY = a[1][i + 1];
            initQi(bX, bY, baiQi);
        }

        for (int i = 0; i < a[0].length; i += 2) {
            int hX = a[0][i];
            int hY = a[0][i + 1];
            heiQi.remove(Arrays.asList(hX, hY));
            baiQi.remove(Arrays.asList(hX, hY));
            int bX = a[1][i];
            int bY = a[1][i + 1];
            heiQi.remove(Arrays.asList(bX, bY));
            baiQi.remove(Arrays.asList(bX, bY));
        }
        return heiQi.size() + " " + baiQi.size();
    }

    private static void initQi(int x, int y, Set<List<Integer>> set) {
        if (x - 1 >= 0) {
            set.add(Arrays.asList(x - 1, y));
        }
        if (x + 1 <= 18) {
            set.add(Arrays.asList(x + 1, y));
        }
        if (y - 1 >= 0) {
            set.add(Arrays.asList(x, y - 1));
        }
        if (y + 1 <= 18) {
            set.add(Arrays.asList(x, y + 1));
        }
    }

    public static void main(String[] args) {
        System.out.println(theQiOfGo(new int[][]{
                {0, 5, 8, 9, 9, 10},
                {5, 0, 9, 9, 9, 8}
        }));
    }
}
