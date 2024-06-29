package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel005
 *
 * @author zhangzihang
 * @since 2024-06-25 11:41
 */
public class Excel005 {
    private static final String[] dev = new String[]{"肖若凝", "郝佳", "王哲", "王普庆", "邓畅", "柴艳艳", "楚松林", "王鹏巍", "邢伟伟", "李子龙", "张子航", "王斐", "李文飞", "周肖杰", "杨凯", "高海为", "李常庆", "杨晨枫"};
    private static final String[] test = new String[]{"王喜花", "白震", "卢陈赓", "余月宏", "韩院朝", "杜贺珍", "罗驰", "梁浩", "王璐璐", "魏师语"};

    public static void main(String[] args) {
        System.out.println(random(new int[]{100000}, 2));
//        System.out.println(findDifferent("",1));
//        bbb();
    }

    private static void aaa() {
        ExcelReader reader = ExcelUtil.getReader("E:\\tttttt\\ydyy分项数据明细-要客产品部-开发平台0624.xlsx");
        reader.setSheet(1);
        List<List<Object>> all = reader.read();
        Map<String, Integer> map = new HashMap<>();
        for (List<Object> row : all) {
            if (row.get(2) != null && row.get(2).toString().contains("BU-KFPT-PRD") || row.get(2).toString().contains("VV-KFPT-PRD")) {
                if (map.containsKey(row.get(2).toString())) {
                    row.set(2, row.get(2).toString() + "-" + (map.get(row.get(2).toString()) + 1));
                } else {
                    map.put(row.get(2).toString(), 1);
                    row.set(2, row.get(2).toString() + "-" + 1);
                }
            }
        }
        ExcelWriter writer = ExcelUtil.getWriter("E:\\tttttt\\123.xlsx");
        writer.write(all);
        writer.close();
    }

    private static void bbb() {
        ExcelReader reader = ExcelUtil.getReader("E:\\tttttt\\跟踪矩阵.xlsx");
        Map<String, String> map = new HashMap<>();
        for (List<Object> row : reader.read()) {
            map.put(row.get(0).toString() + "-1", row.get(1).toString());
            map.put(row.get(0).toString() + "-2", row.get(1).toString());
        }
        ExcelReader reader1 = ExcelUtil.getReader("E:\\tttttt\\1234.xlsx");
        List<List<Object>> all = reader1.read();
        all.sort((o1, o2) -> {
            Long o1Date = toDate(o1.get(3).toString());
            Long o2Date = toDate(o2.get(3).toString());
            if (o1Date.equals(o2Date)) {
                return 0;
            }
            return o1Date > o2Date ? 1 : -1;
        });
        for (List<Object> row : all) {
            String key = row.get(1).toString().replace("BU-", "").replace("VV-", "");
            row.add((int) (Double.parseDouble(row.get(2).toString()) * 8));
            if (map.containsKey(key)) {
                if (row.get(1).toString().contains("BU")) {
                    row.add("进行" + map.get(key) + "的二次优化开发工作");
                } else if (row.get(1).toString().contains("VV")) {
                    row.add("进行" + map.get(key) + "的现场联调测试工作");
                }
            }
        }
        ExcelWriter writer = ExcelUtil.getWriter("E:\\tttttt\\123.xlsx");
        writer.write(all);
        writer.close();
    }

    private static Long toDate(String rec) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
        try {
            return sdf.parse(rec).getTime();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static String random(int[] sum, int m) {
        for (int n : sum) {
            System.out.println(n % 40 == 0 ? n / 40 : n / 40 + 1);
        }
        int n = Arrays.stream(sum).sum();
        int s = n % 40 == 0 ? n / 40 : n / 40 + 1;
        System.out.println(s);
        String[] arr;
        if (m == 1) {
            arr = dev;

        } else {
            arr = test;
        }
        if (s > arr.length || s == 0) {
            StringBuilder sb = new StringBuilder();
            for (String i : arr) {
                sb.append(i).append("、");
            }
            return sb.substring(0, sb.length() - 1);
        }
        List<Integer> indexs = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s; i++) {
            int index = (int) (Math.random() * (arr.length));
            while (indexs.contains(index)) {
                index = (int) (Math.random() * (arr.length));
            }
            indexs.add(index);
            sb.append(arr[index]).append("、");
        }
        return sb.substring(0, sb.length() - 1);
    }

    private static String findDifferent(String s, int m) {
        String[] arr;
        if (m == 1) {
            arr = dev;

        } else {
            arr = test;
        }
        StringBuilder sb = new StringBuilder();
        for (String i : arr) {
            if (!s.contains(i)) {
                sb.append(i).append("、");
            }
        }
        return sb.substring(0, sb.length() - 1);
    }
}
