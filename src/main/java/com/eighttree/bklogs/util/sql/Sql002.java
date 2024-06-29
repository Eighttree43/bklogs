package com.eighttree.bklogs.util.sql;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 对kingbase自动生成的代码进行纠错
 *
 * @author zhangzihang
 * @since 2023-12-26 15:38
 */
public class Sql002 {
    public static void main(String[] args) {
        String sqlPath = "E:\\work\\KingBase\\sql\\开发平台转换后sql\\zentaocompany" + "\\table.sql";
        String sqlPath1 = "E:\\work\\KingBase\\sql\\开发平台转换后sql\\zentaocompany" + "\\table_new.sql";
//        String sqlPath = "E:\\work\\KingBase\\sql\\开发平台转换后sql\\zentaocompany\\ALTER_SQL" + "\\table_constraint_alter.sql";
//        String sqlPath1 = "E:\\work\\KingBase\\sql\\开发平台转换后sql\\zentaocompany\\ALTER_SQL" + "\\table_constraint_alter_new.sql";

        File sql = new File(sqlPath);

        List<String> ss = FileUtil.readUtf8Lines(sql);

        for (int i = 0; i < ss.size(); i++) {
            if ("\\set SQLTERM /".equals(ss.get(i))) {
                ss.set(i, "");
            }
            if ("\\set SQLTERM ;".equals(ss.get(i))) {
                ss.set(i, "");
            }
            if ("/".equals(ss.get(i))) {
                ss.set(i, "");
            }
            if (")".equals(ss.get(i))) {
                ss.set(i, ");");
            }
        }
        for (int i = 1; i < ss.size() - 1; i++) {
            if (!ss.get(i).isEmpty()//不为空
                    && !StrUtil.endWith(ss.get(i), ";")//结尾没有;
                    && ss.get(i - 1).isEmpty() && ss.get(i + 1).isEmpty()//单独语句
            ) {
                System.out.println(ss.get(i));
                ss.set(i, ss.get(i) + ";");//追加;
            }
        }
        System.out.println("=====================================================================");
        //关键字替换
        for (int i = 0; i < ss.size(); i++) {
            if (ss.get(i).contains("CREATE TABLE")) {
                i += 1;
                while (!StrUtil.endWith(ss.get(i), ";")) {
                    ss.set(i, ss.get(i).replace("\tLEFT ", "\t`LEFT` "));
                    ss.set(i, ss.get(i).replace("\tDESC ", "\t`DESC` "));
                    ss.set(i, ss.get(i).replace("\tGROUP ", "\t`GROUP` "));
                    ss.set(i, ss.get(i).replace("\tORDER ", "\t`ORDER` "));
                    ss.set(i, ss.get(i).replace("\tCASE ", "\t`CASE` "));
                    ss.set(i, ss.get(i).replace("\tLEVEL ", "\t`LEVEL` "));
                    ss.set(i, ss.get(i).replace("\tBEGIN ", "\t`BEGIN` "));
                    ss.set(i, ss.get(i).replace("\tEND ", "\t`END` "));
                    ss.set(i, ss.get(i).replace("\tSTART ", "\t`START` "));
                    ss.set(i, ss.get(i).replace("\tUSER ", "\t`USER` "));
                    ss.set(i, ss.get(i).replace("\tFROM ", "\t`FROM` "));
                    ss.set(i, ss.get(i).replace("\tTO ", "\t`TO` "));
                    ss.set(i, ss.get(i).replace("\tCURRENT_TIME ", "\t`CURRENT_TIME` "));
                    ss.set(i, ss.get(i).replace("\tTOP ", "\t`TOP` "));
                    i += 1;
                }
            }
        }
        int typeTotal = 0;
        //修改存在重复TYPE的问题，加上表名
        for (int i = 0; i < ss.size(); i++) {
            if (ss.get(i).contains("CREATE TYPE")) {
                typeTotal++;
                String type = ss.get(i).replace("CREATE TYPE ", "").split(" ")[0];
                int index = i;
                String newType = "";
                while (!ss.get(i).contains("CREATE TABLE")) {
                    i++;
                }
                while (!StrUtil.endWith(ss.get(i), ";")) {
                    if (ss.get(i).contains("CREATE TABLE")) {
                        String tableName = ss.get(i).split(" ")[2];
                        newType = tableName + "_" + type;
                        ss.set(index, ss.get(index).replace(type, newType));
                    }
                    if (ss.get(i).contains(type)) {
                        if (ss.get(i).split(" ")[1].equals(type)) {
                            ss.set(i, ss.get(i).replace(type, newType));
                        }
                    }
                    i++;
                }
                i = index + 1;
            }
        }
        System.out.println("替换的type总数" + typeTotal);
        FileUtil.writeLines(ss, sqlPath1, StandardCharsets.UTF_8);
    }

}
