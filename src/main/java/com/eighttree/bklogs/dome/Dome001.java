package com.eighttree.bklogs.dome;

import java.util.ArrayList;
import java.util.List;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {
    public static final List<Integer> LIST = new ArrayList<>();

    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = () -> {
            synchronized (LIST) {
                for (int i = 0; i < 10000; i++) {
                    LIST.add(i);
                }
            }
        };
        for (int i = 0; i < 2; i++) {
            new Thread(runnable).start();
        }

        Thread.sleep(1000);
        System.out.println(LIST.size());
        LIST.clear();
    }
}
