package com.eighttree.bklogs.util.sql;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;

import java.io.File;
import java.util.List;

/**
 * 获取关键字所在的表和数据库
 *
 * @author zhangzihang
 * @since 2024-01-02 11:00
 */
public class Sql004 {
    public static void main(String[] args) {
        String sqlPath = "E:\\tttttt\\alldb.sql";
        File sql = new File(sqlPath);

        List<String> ss = FileUtil.readUtf8Lines(sql);
        int sum = 1;
        for (int i = 0; i < ss.size(); i++) {
            if (StrUtil.containsIgnoreCase(ss.get(i), "`TOP`")) {
                int index = i;
                while (!ss.get(index).contains("CREATE TABLE")) {
                    index--;
                }
                String table = takeName(ss.get(index));
                while (!ss.get(index).contains("CREATE DATABASE")) {
                    index--;
                }
                String database = takeName(ss.get(index));
                System.out.println(sum + "\t" + database + "\t" + table);
                sum++;
            }
        }
    }

    private static String takeName(String s) {
        int start = s.indexOf("`");
        int end = s.indexOf('`', start + 1);
        return s.substring(start + 1, end);
    }
}
