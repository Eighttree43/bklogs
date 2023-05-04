package com.eighttree.bklogs.util.sortUtil;

/**
 * 冒泡排序 类
 *
 * @author Eighttree
 * @since 2023/5/4 15:17
 */
public class BubbleSort {
    /**
     * 冒泡排序
     *
     * @param asc  true 升序
     * @param nums 初始数组
     */
    public void sort(int[] nums, boolean asc) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 1; j < nums.length - i; j++) {
                boolean b = (nums[j] < nums[j - 1] && asc) || (nums[j] > nums[j - 1] && !asc);
                if (b) {
                    int temp = nums[j];
                    nums[j] = nums[j - 1];
                    nums[j - 1] = temp;
                }
            }
        }
    }
}
