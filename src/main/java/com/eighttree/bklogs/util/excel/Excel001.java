package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel001 类
 *
 * @author Eighttree
 * @since 2023/5/22 10:48
 */
public class Excel001 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();


        ExcelReader reader = ExcelUtil.getReader("D:\\add\\软件开发日志.xlsx");
        List<List<Object>> all = reader.read();
        for (List<Object> one : all) {
            String name = one.get(2).toString();
            if (map.containsKey(name)) {
                Integer num = strToNum(one.get(4).toString());
                map.put(name, map.get(name) + num);
            } else {
                map.put(name, strToNum(one.get(4).toString()));
            }
        }
        ExcelWriter writer = ExcelUtil.getWriter("D:\\add\\工时.xlsx");
        writer.writeRow(map, true);
        writer.close();
    }

    private static Integer strToNum(String str) {

        Integer num = 0;
        try {
            str = str.replaceAll(" ", "");
            num = Integer.valueOf(str);
        } catch (Exception e) {
            System.out.println("转换失败=====>" + str);
            return 0;
        }
        return num;
    }
}
