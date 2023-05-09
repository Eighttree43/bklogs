package com.eighttree.bklogs.algorithm.leetcode;

/**
 * <a href="https://leetcode.cn/problems/time-needed-to-inform-all-employees/">通知所有员工所需的时间</a>
 *
 * @author Eighttree
 * @since 2023/5/5 13:36
 */
public class Code1376 {
    int headId;
    int[] manager;
    int[] informTime;
    Node[] x;

    /**
     * 公司总负责人想要向公司所有员工通告一条紧急消息。他将会首先通知他的直属下属们，然后由这些下属通知他们的下属，直到所有的员工都得知这条紧急消息。
     *
     * @param n          n名员工
     * @param headID     总负责人id
     * @param manager    manage[i]表示第i名员工的直属负责人，对于总负责人，manager[headID] = -1。题目保证从属关系可以用树结构显示
     * @param informTime 第 i 名员工需要 informTime[i] 分钟来通知它的所有直属下属，也就是说在 informTime[i] 分钟后，他的所有直属下属都可以开始传播这一消息
     * @return 通知所有员工这一紧急消息所需要的分钟数 。
     */
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        this.headId = headID;
        this.manager = manager;
        this.informTime = informTime;
        this.x = new Node[n];

        Node head = new Node(0);
        x[headId] = head;

        int maxTime = 0;

        for (int i = 0; i < n; i++) {
            if (x[i] == null) {
                countTime(i);

                Node node = new Node(x[manager[i]].time + informTime[manager[i]]);
                x[i] = node;

                if (informTime[i] == 0 && maxTime < node.time) {
                    maxTime = node.time;
                }
            } else if (informTime[i] == 0 && maxTime < x[i].time) {
                maxTime = x[i].time;
            }
        }
        return maxTime;
    }

    /**
     * 以id为基准，递归计算其所有负责人的时间
     *
     * @param id 基准id
     */
    private void countTime(int id) {
        if (id == headId || x[id] != null) {
            return;
        }
        countTime(manager[id]);
        int sId = manager[id];
        if (x[sId] == null) {
            Node node = new Node(informTime[manager[sId]] + x[manager[sId]].time);
            x[sId] = node;
        }
    }

    private class Node {
        //被通知到所需要的时间
        private int time;

        //是否有下
        public Node(int time) {
            this.time = time;
        }
    }

    public static void main(String[] args) {
        int n = 7;
        int headId = 6;
        int[] manager = {1, 2, 3, 4, 5, 6, -1};
        int[] informTime = {0, 6, 5, 4, 3, 2, 1};

        Code1376 c = new Code1376();
        System.out.println(c.numOfMinutes(n, headId, manager, informTime));
    }
}
