package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.text.SimpleDateFormat;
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
    public static void main(String[] args) {
//        bbb();
        System.out.println(4192.0 / 20.0 * 5);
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
            map.put(row.get(1).toString() + "-2", row.get(0).toString());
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
            row.add(Integer.parseInt(row.get(2).toString()) * 8);
            if (map.containsKey(key)) {
                if (row.get(1).toString().contains("BU")) {
                    row.add("进行" + map.get(key) + "的开发工作");
                } else if (row.get(1).toString().contains("VV")) {
                    row.add("进行" + map.get(key) + "的测试工作");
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
}
