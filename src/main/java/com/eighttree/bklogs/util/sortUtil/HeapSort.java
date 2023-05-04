package com.eighttree.bklogs.util.sortUtil;

/**
 * 堆排序
 *
 * @author Eighttree
 * @since 2023/5/4 16:07
 */
public class HeapSort {
    private int[] nums;

    private int size;
    private boolean asc;

    public void sort(int[] nums, boolean asc) {
        this.nums = nums;
        this.size = nums.length;
        this.asc = asc;
        buildHeap();
        for (int i = 0; i < nums.length; i++) {
            peelHeap();
        }
    }


    private void buildHeap() {
        for (int i = size - 1; i >= 0; i--) {
            swapHeap(i);
        }
    }

    private void peelHeap() {
        swapNum(0, size - 1);
        size -= 1;
        swapHeap(0);
    }

    private void swapHeap(int i) {
        int lc = 2 * i + 1;
        int rc = 2 * i + 2;
        //交换后的坐标
        int index = size;

        if (lc >= size) {
            return;
        }
        // 判断是否需要交换
        // 先判断有没有右子节点
        if (rc < size) {
            if (asc) {
                index = nums[lc] > nums[rc] ? lc : rc;
            } else {
                index = nums[lc] < nums[rc] ? lc : rc;
            }
            boolean b = (asc && nums[i] < nums[index]) || (!asc && nums[i] > nums[index]);
            if (b) {
                swapNum(index, i);
            } else {
                index = size;
            }
        } else {
            boolean b = (asc && nums[i] < nums[lc]) || (!asc && nums[i] > nums[lc]);
            if (b) {
                swapNum(lc, i);
                index = lc;
            }
        }
        swapHeap(index);
    }

    private void swapNum(int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
