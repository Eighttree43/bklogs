package com.eighttree.bklogs.util;

import cn.hutool.core.util.RandomUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * ArrayUtil 类
 *
 * @author Eighttree
 * @since 2023/4/28 15:48
 */
public class ArrayUtil {
    /**
     * 将形如 "[[1,2,3],[1,2,3],[1,2,3]]" 的字符串转换成二维数组
     *
     * @param str 原始字符串
     * @return 数组
     */
    public static int[][] twoArray(String str) {
        str = str.replaceAll("]", "");
        String[] temp = str.split("\\[");
        int[][] res = new int[temp.length - 2][];
        for (int i = 2; i < temp.length; i++) {
            String s = temp[i];
            s = s.replaceAll("\\[", "");
            if (s.isEmpty()) {
                continue;
            }
            String[] s1 = s.split(",");
            int[] ints = new int[s1.length];
            for (int j = 0; j < s1.length; j++) {
                ints[j] = Integer.parseInt(s1[j]);
            }
            res[i - 2] = ints;
        }
        return res;
    }

    /**
     * 将形如 "[1,2,3]" 的字符串转换成一维数组
     *
     * @param str 原始字符串
     * @return 数组
     */
    public static int[] oneArray(String str) {
        str = str.replaceAll("]", "");
        str = str.replaceAll("\\[", "");
        String[] temp = str.split(",");
        int[] res = new int[temp.length];
        for (int i = 0; i < temp.length; i++) {
            res[i] = Integer.parseInt(temp[i]);
        }
        return res;
    }

    /**
     * 生成随机一维数组
     *
     * @param size  数组大小
     * @param limit 整数大小限制
     * @return 一维数组
     */
    public static int[] randomArray(int size, int limit) {
        int[] nums = new int[size];
        for (int i = 0; i < size; i++) {
            nums[i] = RandomUtil.randomInt(limit);
        }
        return nums;
    }

    public static <T> List<List<T>> toList(T[][] array) {
        List<List<T>> res = new ArrayList<>();
        for (T[] ts : array) {
            res.add(new ArrayList<>(List.of(ts)));
        }
        return res;
    }
}
