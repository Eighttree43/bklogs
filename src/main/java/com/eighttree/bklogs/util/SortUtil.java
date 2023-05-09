package com.eighttree.bklogs.util;

import cn.hutool.core.date.DateUtil;
import com.eighttree.bklogs.util.sortUtil.BubbleSort;
import com.eighttree.bklogs.util.sortUtil.HeapSort;
import com.eighttree.bklogs.util.sortUtil.QuickSort;

import java.util.Arrays;
import java.util.Date;

/**
 * SortUtil 类
 *
 * @author Eighttree
 * @since 2023/5/4 15:17
 */
public class SortUtil {
    /**
     * 快速排序
     *
     * @param nums 待排序数组
     * @param asc  true 升序
     */
    public static void quickSort(int[] nums, boolean asc) {
        QuickSort quickSort = new QuickSort();
        quickSort.sort(nums, asc);
    }

    /**
     * 冒泡排序
     *
     * @param nums 待排序数组
     * @param asc  true 升序
     */
    public static void bubbleSort(int[] nums, boolean asc) {
        BubbleSort bubbleSort = new BubbleSort();
        bubbleSort.sort(nums, asc);
    }

    /**
     * 堆排序
     *
     * @param nums 待排序数组
     * @param asc  true 升序
     */
    public static void heapSort(int[] nums, boolean asc) {
        HeapSort heapSort = new HeapSort();
        heapSort.sort(nums, asc);
    }

    private static boolean isOk(int[] nums1) {
        int[] nums2 = new int[nums1.length];
        System.arraycopy(nums1, 0, nums2, 0, nums1.length);
        Arrays.sort(nums2);
        for (int i = 0; i < nums1.length; i++) {
            if (nums2[i] != nums1[i]) {
                System.out.println("出现错误,下标==>" + i);
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int size = 10000000;
        int limit = 10000;
//
//        int[] nums = ArrayUtil.randomArray(size, limit);
//        SortUtil.heapSort(nums, true);
//
//        System.out.println(isOk(nums));

//        Date bb = new Date();
//        SortUtil.bubbleSort(nums, true);
//        Date be = new Date();
//        System.out.println("冒泡排序耗时===>" + DateUtil.betweenMs(bb, be) + "ms");

        int[] a = ArrayUtil.randomArray(size, limit);
        Date ab = new Date();
        Arrays.sort(a);
        Date ae = new Date();
        System.out.println("系统排序耗时===>" + DateUtil.betweenMs(ab, ae) + "ms");

        int[] k = ArrayUtil.randomArray(size, limit);
        Date kb = new Date();
        SortUtil.quickSort(k, true);
        Date ke = new Date();
        System.out.println("快速排序耗时===>" + DateUtil.betweenMs(kb, ke) + "ms");
//
        int[] h = ArrayUtil.randomArray(size, limit);
        Date hb = new Date();
        SortUtil.heapSort(h, true);
        Date he = new Date();
        System.out.println("堆排序耗时===>" + DateUtil.betweenMs(hb, he) + "ms");
//        System.out.println(Arrays.toString(nums));
    }
}
