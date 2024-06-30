package com.eighttree.bklogs.algorithm.od.simulated.three;

/**
 * 能够勾勒出来的矩形的最大面积
 *
 * @author zhangzihang
 * @since 2024-06-30 23:12
 */
public class Code002 {
    public static void main(String[] args) {
        Integer[] heights = {2, 1, 5, 6, 2, 3, 0, 10, 10};
        int max = 0;
        for (int i = 0; i < heights.length; i++) {
            int minHeight = heights[i];
            for (int j = i; j < heights.length; j++) {
                if (heights[j] == 0) {
                    break;
                } else {
                    minHeight = Math.min(minHeight, heights[j]);
                    max = Math.max(max, minHeight * (j - i + 1));
                }
            }
        }
        System.out.println(max);
    }
}
