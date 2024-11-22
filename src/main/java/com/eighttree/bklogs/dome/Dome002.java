package com.eighttree.bklogs.dome;


import cn.hutool.core.util.RandomUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Dome002 {
    public static void main(String[] args) {
        List<String> country = List.of("美国", "韩国", "法国", "德国", "英国", "利比亚", "伊拉克", "古巴", "苏联", "尤里");
        List<String> x = new ArrayList<>();
        while (x.size() < 7) {
            String s = RandomUtil.randomEle(country);
            if (!x.contains(s)) {
                x.add(s);
            }
        }
        x.forEach(System.out::println);
    }
}
