package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * Excel002
 *
 * @author zhangzihang
 * @since 2023-07-12 16:22
 */
public class Excel002 {
    public static void main(String[] args) {
        List<List<Object>> rows = new ArrayList<>();
        ExcelReader reader = null;
        int sheetIndex = 0;
        while (true) {
            try {
                reader = ExcelUtil.getReader("E:\\tttttt\\开发平台-功能点.xlsx", sheetIndex);
                List<List<Object>> temp = reader.read();
                if (temp.size() != 0) {
                    rows.addAll(temp);
                } else {
                    break;
                }
                sheetIndex++;
                reader.close();
            } catch (Exception e) {
                if (reader != null) {
                    reader.close();
                }
                System.out.println(e.getMessage());
                break;
            }
        }
        int count = 0;
        for (List<Object> row : rows) {
            int gong = 0;
            try {
                gong = Integer.parseInt(row.get(4).toString());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            count += gong;
        }
        System.out.println("总行数：" + rows.size());
        System.out.println("功能点数：" + count);
        System.out.println("总价钱：" + count * 500);
    }
}
