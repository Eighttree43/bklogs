package com.eighttree.bklogs.algorithm.od.simulated.two;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * 请你设计并实现一个满足 LRU (最近最少使用) 缓存 约束的数据结构
 *
 * @author zhangzihang
 * @since 2024-06-30 19:50
 */
public class Code001 {
    List<Integer> list = new LinkedList<>();
    Map<Integer, Integer> map = new LinkedHashMap<>();
    int max = 0;

    public static void main(String[] args) {
        Code001 code001 = new Code001();
        String[] one = {"LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"};
        Integer[][] two = {{2}, {1, 1}, {2, 2}, {1}, {3, 3}, {2}, {4, 4}, {1}, {3}, {4}};
        for (int i = 0; i < one.length; i++) {
            if ("LRUCache".equals(one[i])) {
                code001.max = two[i][0];
                System.out.println("null");
            } else if ("put".equals(one[i])) {
                code001.put(two[i][0], two[i][1]);
                System.out.println("null");
            } else if ("get".equals(one[i])) {
                System.out.println(code001.get(two[i][0]));
            }
        }
    }

    private int get(int key) {
        if (map.containsKey(key)) {
            list.remove((Object) key);
            list.add(0, key);
            return map.get(key);
        } else {
            return -1;
        }
    }

    private void put(int key, int value) {
        if (map.containsKey(key)) {
            map.put(key, value);
            list.remove((Object) key);
        } else if (map.size() == max) {
            map.remove(list.get(list.size() - 1));
            list.remove(list.size() - 1);
            map.put(key, value);
        } else {
            map.put(key, value);
        }
        list.add(0, key);
    }
}
