package com.eighttree.bklogs.algorithm.od;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 寻找身高相近的小朋友
 *
 * @author zhangzihang
 * @since 2024-06-27 11:16
 */
public class Code001 {
    public static String lookingForChildrenOfSimilarHeight(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>(a[1]);
        for (int i : b) {
            res.add(i - a[0]);
        }
        //排序
        res.sort(((o1, o2) -> {
            if (Objects.equals(o1, o2)) {
                return 0;
            }
            if (Math.abs(o1) == Math.abs(o2)){
                return o1 > o2 ? 1 : -1;
            }
            return Math.abs(o1) > Math.abs(o2) ? 1 : -1;
        }));
        StringBuilder sb = new StringBuilder();
        res.forEach(i -> sb.append(i + a[0]).append(" "));
        return sb.substring(0, sb.length() - 1);
    }

    public static void main(String[] args) {
        System.out.println(lookingForChildrenOfSimilarHeight(new int[]{100, 10}, new int[]{95, 96, 97, 98, 99, 101, 102, 103, 104, 105}));
    }
}
