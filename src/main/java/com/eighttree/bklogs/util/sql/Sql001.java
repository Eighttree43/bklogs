package com.eighttree.bklogs.util.sql;

import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.*;

/**
 * Sql001
 *
 * @author zhangzihang
 * @since 2023-11-03 09:34
 */
@Slf4j
public class Sql001 {
    public static void main(String[] args) throws Exception {
        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://127.0.0.1:3306/datains?useUnicode=true&useSSL=false&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true&nullCatalogMeansCurrent=true";
        String user = "root";
        String password = "431267212";
        //获取数据库链接
        Class.forName(driver);
        Connection connection = DriverManager.getConnection(url, user, password);

        DatabaseMetaData metaData = connection.getMetaData();
        log.info("获取数据表中...");
        // 获取所有表
        ResultSet tableResultSet = metaData.getTables(null, connection.getCatalog(), null, new String[]{"TABLE"});
        log.info("字段处理中...");
        List<List<String>> hang = new ArrayList<>();
        List<List<String>> tableList = new ArrayList<>();
        while (tableResultSet.next()) {
            String tableName = tableResultSet.getString("TABLE_NAME");
            String tableComment = tableResultSet.getString("REMARKS");
            hang.add(Arrays.asList(null, null, null, null));
            hang.add(Arrays.asList(tableName));
            if (tableComment != null && !tableComment.isEmpty()) {
                hang.add(Arrays.asList(tableComment));
            }
            hang.add(Arrays.asList("序号", "字段名称", "字段类型", "长度", "描述"));
//            tableList.add(Arrays.asList(tableComment, tableName));
            // 获取表字段结构
            ResultSet columnResultSet = metaData.getColumns(null, "%", tableName, "%");

            int i = 1;
            while (columnResultSet.next()) {
                // 字段名称
                String columnName = columnResultSet.getString("COLUMN_NAME");
                // 数据类型
                String columnType = columnResultSet.getString("TYPE_NAME");
                // 字段长度
                int columnSize = columnResultSet.getInt("COLUMN_SIZE");
                // 描述
                String remarks = columnResultSet.getString("REMARKS");
                hang.add(Arrays.asList(String.valueOf(i), columnName, columnType, String.valueOf(columnSize), remarks));
                i++;
            }
        }
        log.info("写出到文件中...");
        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\datains_v1.9.1_db.xlsx");
        writer.write(hang).write(tableList);
        writer.close();
        log.info("执行完成！");
    }

    private static void columnRate(List<List<String>> list) {
        Map<String, Integer> map = new HashMap<>();
        for (List<String> a : list) {
            if (a.size() >= 4) {
                String name = a.get(2);
                if (map.containsKey(name)) {
                    map.put(name, map.get(name) + 1);
                } else {
                    map.put(name, 1);
                }
            }
        }
        List<List<Object>> r = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            r.add(Arrays.asList(entry.getKey(), entry.getValue()));
        }
        r.sort((o1, o2) -> {
            int a = (int) o1.get(1);
            int b = (int) o2.get(1);
            return Integer.compare(b, a);
        });
        for (List<Object> x : r) {
            System.out.println(x);
        }
    }
}
