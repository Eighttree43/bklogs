package com.eighttree.bklogs.leetcode;

import com.eighttree.bklogs.util.ArrayUtil;

import java.util.Arrays;

/**
 * Code2164 类
 *
 * @author Eighttree
 * @since 2023/5/4 10:02
 */
public class Code2164 {
    /**
     * <a href="https://leetcode.cn/problems/sort-even-and-odd-indices-independently/">对奇偶下标分别排序</a>
     * <p>
     * 按 非递增 顺序排列 nums 奇数下标 上的所有值。
     * <p>
     * · 举个例子，如果排序前 nums = [4,1,2,3] ，对奇数下标的值排序后变为 [4,3,2,1] 。奇数下标 1 和 3 的值按照非递增顺序重排。
     * <p>
     * 按 非递减 顺序排列 nums 偶数下标 上的所有值。
     * <p>
     * · 举个例子，如果排序前 nums = [4,1,2,3] ，对偶数下标的值排序后变为 [2,1,4,3] 。偶数下标 0 和 2 的值按照非递减顺序重排
     *
     * @param nums 初始数组
     * @return 排序结果
     */
    public int[] sortEvenOdd(int[] nums) {
        int size = nums.length;
        for (int i = 0; i < size; i += 2) {
            for (int j = 0; j < size - i; j += 2) {
                if (j > 0 && nums[j] < nums[j - 2]) {
                    int temp = nums[j];
                    nums[j] = nums[j - 2];
                    nums[j - 2] = temp;
                }
                if (j - 1 > 0 && j + 1 < size - i && nums[j + 1] > nums[j - 1]) {
                    int temp = nums[j + 1];
                    nums[j + 1] = nums[j - 1];
                    nums[j - 1] = temp;
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        Code2164 c = new Code2164();
        System.out.println(Arrays.toString(c.sortEvenOdd(ArrayUtil.oneArray("[4,1,2,4,56,46,1,1,12,1,54,5,3]"))));
    }
}
