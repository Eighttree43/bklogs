package com.eighttree.bklogs.dome;

/**
 * ArraySort
 *
 * @author zhangzihang
 * @since 2023-06-28 17:44
 */
public class ArraySort implements Runnable {
    private final int num;

    public ArraySort(int num) {
        this.num = num;
    }

    public static void main(String[] args) {
        int[] nums = {154, 45, 798, 54, 89, 14, 1, 65, 621, 6};
        for (int i : nums) {
            new Thread(new ArraySort(i)).start();
        }
    }

    @Override
    public void run() {
        try {
            Thread.sleep(num);
            System.out.println(num);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
