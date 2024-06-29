package com.eighttree.bklogs.dome;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;

/**
 * ZipUtil
 *
 * @author zhangzihang
 * @since 2023-06-16 17:29
 */
public class ZipUtils {
    public static void main(String[] args) {
        String[] xuqiu = new String[]{"肖若凝"};
        String[] qianduan = new String[]{"郝佳", "王哲", "王普庆", "邓畅", "柴艳艳"};
        String[] houduan = new String[]{"楚松林", "王鹏巍", "邢伟伟", "李子龙", "张子航", "王斐", "李文飞", "周肖杰", "杨凯"};
        String[] anzhuo = new String[]{"高海为", "李常庆"};
        String[] zong = new String[]{"肖若凝", "郝佳", "王哲", "王普庆", "邓畅", "柴艳艳", "楚松林", "王鹏巍", "邢伟伟", "李子龙", "张子航", "王斐", "李文飞", "周肖杰", "杨凯", "高海为", "李常庆"};
        int bi = 919;

        int d = (bi * 193) / 919;
//        d = 1;

        System.out.println("需要天：" + d);
        System.out.println("===================================");
        Random rand = new Random();
        int zgs = 0;
        for (int i = 0; i < bi; i++) {
            int t = rand.nextInt(2) + 1;
            zgs += t;
            System.out.println(t);
        }
        System.out.println("总人日：" + zgs);
        System.out.println("===================================");
        System.out.println("需要人：" + zgs / d);

        Set<Integer> set = new HashSet<>();

        getR(zong.length, zgs / d, set);
        Iterator<Integer> it = set.iterator();
        StringBuilder name = new StringBuilder();
        while (it.hasNext()) {
            name.append(zong[it.next()]).append("、");
        }
        System.out.println(name);
        for (int i = 0; i < zong.length; i++) {
            if (!set.contains(i)) {
                System.out.println("set.add(" + i + ");");
            }
        }
    }

    private static Set<Integer> getR(int length, int i, Set<Integer> set) {
        Random random = new Random();
        while (set.size() < i) {
            int index = random.nextInt(length);
            set.add(index);
        }
        return set;
    }
}


