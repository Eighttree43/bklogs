package com.eighttree.bklogs.util.sortUtil;

/**
 * 快速排序工具类
 *
 * @author Eighttree
 * @since 2023/5/4 15:14
 */
public class QuickSort {
    private boolean asc;

    /**
     * 快速排序
     *
     * @param nums 初始数组
     * @param asc  true 升序
     */
    public void sort(int[] nums, boolean asc) {
        this.asc = asc;
        quickSort(nums, 0, nums.length - 1);
    }

    /**
     * 快速排序
     *
     * @param nums 初始数组
     * @param l    左标
     * @param r    右标
     */
    private void quickSort(int[] nums, int l, int r) {
        if (r >= nums.length || l >= r) {
            return;
        }
        int tempL = l;
        int tempR = r;
        int flag = nums[l];
        int index = l;
        while (tempL < tempR) {
            for (; tempL < tempR; tempR--) {
                boolean b = (nums[tempR] < flag && asc) || (nums[tempR] > flag && !asc);
                if (b) {
                    int temp = nums[tempR];
                    nums[tempR] = nums[index];
                    nums[index] = temp;
                    index = tempR;
                    break;
                }
            }
            for (; tempL < tempR; tempL++) {
                boolean b = (nums[tempL] > flag && asc) || (nums[tempL] < flag && !asc);
                if (b) {
                    int temp = nums[tempL];
                    nums[tempL] = nums[index];
                    nums[index] = temp;
                    index = tempL;
                    break;
                }
            }
        }
        quickSort(nums, l, index);
        quickSort(nums, index + 1, r);
    }
}
