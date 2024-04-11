package com.eighttree.bklogs.util.sql;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        String url = "jdbc:mysql://192.168.184.34:3306/yitian_pre?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&nullCatalogMeansCurrent=true&allowPublicKeyRetrieval=true&&zeroDateTimeBehavior=convertToNull";
        String user = "root";
        String password = "Jpc3*iOiJr%W7lcm";
        //获取数据库链接
        Class.forName(driver);
        Connection connection = DriverManager.getConnection(url, user, password);

        DatabaseMetaData metaData = connection.getMetaData();
        log.info("获取数据表中...");
        // 获取所有表
        ResultSet tableResultSet = metaData.getTables(null, null, "infra_%", new String[]{"TABLE"});
        log.info("字段处理中...");
        List<List<String>> hang = new ArrayList<>();
        List<List<String>> tableList = new ArrayList<>();
        while (tableResultSet.next()) {
            String tableName = tableResultSet.getString("TABLE_NAME");
            String tableComment = tableResultSet.getString("REMARKS");
            hang.add(Collections.singletonList(StrUtil.isEmpty(tableComment) ? tableName : tableComment));
            tableList.add(Arrays.asList(tableComment, tableName));
            // 获取表字段结构
            ResultSet columnResultSet = metaData.getColumns(null, "%", tableName, "%");

            int i = 1;
            while (columnResultSet.next()) {
                // 字段名称
                String columnName = columnResultSet.getString("COLUMN_NAME");
                // 数据类型
                String columnType = columnResultSet.getString("TYPE_NAME");
                // 描述
                String remarks = columnResultSet.getString("REMARKS");
                hang.add(Arrays.asList(String.valueOf(i), remarks, columnName, columnType));
                i++;
            }
        }
        log.info("写出到文件中...");
        ExcelWriter writer = ExcelUtil.getWriter("E:\\tttttt\\翼填.xlsx");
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
