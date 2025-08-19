package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel008
 *
 * @author zhangzihang
 * @since 2025-07-21 16:44
 */
public class Excel008 {
    public static void main(String[] args) {
        ExcelReader reader = ExcelUtil.getReader("C:\\AAA\\tttttt\\无标题2.xlsx");
        List<List<Object>> all = reader.read();
        Map<String, List<List<Object>>> map = new HashMap<>();
        for (List<Object> one : all) {
            String key = one.get(1).toString() + one.get(2).toString() + one.get(3).toString() + one.get(4).toString();
            if (!map.containsKey(key)) {
                one.add("绿");
                map.put(key, new ArrayList<>());
                map.get(key).add(one);
            } else {
                System.out.println("'" + one.get(0).toString() + "'");
                one.add("红");
                map.get(key).add(one);
            }
        }
        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\12345.xlsx");
        writer.write(all);
        writer.close();
    }
}
