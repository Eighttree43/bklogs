package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/the-employee-that-worked-on-the-longest-task/">处理用时最长的那个任务的员工</a>
 *
 * @author Eighttree
 * @since 2023/5/5 10:49
 */
public class Code2432 {
    /**
     * 共有n位员工，每位员工都有一个从0到n-1的唯一id。
     *
     * @param n    n位员工
     * @param logs logs[i] = [id i, leaveTime i]
     *             <p>
     *             · （id i）是处理第i个任务的员工的id，且
     *             <p>
     *             · （leaveTime i）是员工完成第i个任务的时刻。所有（leaveTime i）的值都是唯一的
     *             <p>
     *             · 第 i 个任务在第 (i - 1) 个任务结束后立即开始，且第 0 个任务从时刻 0 开始
     * @return 处理用时最长的那个任务的员工的id。如果存在两个或多个员工同时满足，则返回几人中最小的id
     */
    public int hardestWorker(int n, int[][] logs) {
        int maxTime = logs[0][1];
        int id = logs[0][0];
        for (int i = 1; i < logs.length; i++) {
            if (logs[i][1] - logs[i - 1][1] > maxTime) {
                maxTime = logs[i][1] - logs[i - 1][1];
                id = logs[i][0];
            }
            if (logs[i][1] - logs[i - 1][1] == maxTime && id > logs[i][0]) {
                id = logs[i][0];
            }
        }
        return id;
    }
}
