package com.eighttree.bklogs.algorithm.od;

/**
 * 用连续自然数之和来表达整数
 *
 * @author zhangzihang
 * @since 2024-06-27 14:05
 */
public class Code003 {
    public static void functions(int x) {
        int time = 0;
        for (long i = 1; i <= x; i++) {
            long begin = (2L * x - i * i + i) / (2L * i);
            if (begin < 1) {
                break;
            }
            if (((begin + begin + i - 1) * i) / 2 == x) {
                time++;
                StringBuilder sb = new StringBuilder();
                sb.append(x).append("=");
                for (int j = (int) begin; j < i + begin; j++) {
                    sb.append(j).append("+");
                }
                System.out.println(sb.substring(0, sb.length() - 1));
            }
        }
        System.out.println("Result:" + time);
    }

    public static void main(String[] args) {
        functions(104157626);

    }

}
