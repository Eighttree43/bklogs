package com.eighttree.bklogs.util.excel;

import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Excel009
 *
 * @author zhangzihang
 * @since 2025-08-13 16:11
 */
public class Excel009 {
    static List<List<String>> all = new ArrayList<>();

    public static void main(String[] args) {
        one();
        two();
        ExcelWriter writer = ExcelUtil.getWriter("C:\\AAA\\tttttt\\12345.xlsx");
        writer.write(all);
        writer.close();
    }

    public static void one() {
        JSONArray array = JSONArray.parseArray("[\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0101_01\",\n" +
                "    \"description\": \"#1焚烧线启停状态\",\n" +
                "    \"tableField\": \"M1\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0102_01\",\n" +
                "    \"description\": \"#2焚烧线启停状态\",\n" +
                "    \"tableField\": \"M3\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0103_01\",\n" +
                "    \"description\": \"#3焚烧线启停状态\",\n" +
                "    \"tableField\": \"M5\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0104_01\",\n" +
                "    \"description\": \"#4焚烧线启停状态\",\n" +
                "    \"tableField\": \"M7\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0101_02\",\n" +
                "    \"description\": \"#1焚烧炉炉温(℃)\",\n" +
                "    \"tableField\": \"M40001\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0102_02\",\n" +
                "    \"description\": \"#2焚烧炉炉温(℃)\",\n" +
                "    \"tableField\": \"M40003\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0103_02\",\n" +
                "    \"description\": \"#3焚烧炉炉温(℃)\",\n" +
                "    \"tableField\": \"M40005\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0104_02\",\n" +
                "    \"description\": \"#4焚烧炉炉温(℃)\",\n" +
                "    \"tableField\": \"M40007\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0201_01\",\n" +
                "    \"description\": \"#1引风机转速(rmp)\",\n" +
                "    \"tableField\": \"M40009\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0202_01\",\n" +
                "    \"description\": \"#2引风机转速(rmp)\",\n" +
                "    \"tableField\": \"M40011\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0203_01\",\n" +
                "    \"description\": \"#3引风机转速(rmp)\",\n" +
                "    \"tableField\": \"M40013\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0204_01\",\n" +
                "    \"description\": \"#4引风机转速(rmp)\",\n" +
                "    \"tableField\": \"M40015\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0201_0101_02\",\n" +
                "    \"description\": \"#1发电机的功率(MW)\",\n" +
                "    \"tableField\": \"M40019\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0202_0102_02\",\n" +
                "    \"description\": \"#2发电机的功率(MW)\",\n" +
                "    \"tableField\": \"M40023\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_01\",\n" +
                "    \"description\": \"1号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"tableField\": \"M40025\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_02\",\n" +
                "    \"description\": \"1号污染烟气排放烟温(℃)\",\n" +
                "    \"tableField\": \"M40027\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_03\",\n" +
                "    \"description\": \"1号污染烟气排放烟压(KPa)\",\n" +
                "    \"tableField\": \"M40029\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_04\",\n" +
                "    \"description\": \"1号污染烟气排放O2(%)\",\n" +
                "    \"tableField\": \"M40031\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_05\",\n" +
                "    \"description\": \"1号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"tableField\": \"M40033\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_06\",\n" +
                "    \"description\": \"1号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40035\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_07\",\n" +
                "    \"description\": \"1号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"tableField\": \"M40037\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_08\",\n" +
                "    \"description\": \"1号污染烟气排放HF(mg/m³)\",\n" +
                "    \"tableField\": \"M40039\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_09\",\n" +
                "    \"description\": \"1号污染烟气排放CO(mg/m³)\",\n" +
                "    \"tableField\": \"M40041\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_10\",\n" +
                "    \"description\": \"1号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"tableField\": \"M40043\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_11\",\n" +
                "    \"description\": \"1号污染烟气排放NO(mg/m³)\",\n" +
                "    \"tableField\": \"M40045\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0101_0301_12\",\n" +
                "    \"description\": \"1号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40047\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_01\",\n" +
                "    \"description\": \"2号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"tableField\": \"M40049\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_02\",\n" +
                "    \"description\": \"2号污染烟气排放烟温(℃)\",\n" +
                "    \"tableField\": \"M40051\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_03\",\n" +
                "    \"description\": \"2号污染烟气排放烟压(KPa)\",\n" +
                "    \"tableField\": \"M40053\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_04\",\n" +
                "    \"description\": \"2号污染烟气排放O2(%)\",\n" +
                "    \"tableField\": \"M40055\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_05\",\n" +
                "    \"description\": \"2号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"tableField\": \"M40057\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_06\",\n" +
                "    \"description\": \"2号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40059\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_07\",\n" +
                "    \"description\": \"2号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"tableField\": \"M40061\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_08\",\n" +
                "    \"description\": \"2号污染烟气排放HF(mg/m³)\",\n" +
                "    \"tableField\": \"M40063\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_09\",\n" +
                "    \"description\": \"2号污染烟气排放CO(mg/m³)\",\n" +
                "    \"tableField\": \"M40065\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_10\",\n" +
                "    \"description\": \"2号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"tableField\": \"M40067\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_11\",\n" +
                "    \"description\": \"2号污染烟气排放NO(mg/m³)\",\n" +
                "    \"tableField\": \"M40069\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0102_0301_12\",\n" +
                "    \"description\": \"2号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40071\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_01\",\n" +
                "    \"description\": \"3号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"tableField\": \"M40073\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_02\",\n" +
                "    \"description\": \"3号污染烟气排放烟温(℃)\",\n" +
                "    \"tableField\": \"M40075\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_03\",\n" +
                "    \"description\": \"3号污染烟气排放烟压(KPa)\",\n" +
                "    \"tableField\": \"M40077\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_04\",\n" +
                "    \"description\": \"3号污染烟气排放O2(%)\",\n" +
                "    \"tableField\": \"M40079\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_05\",\n" +
                "    \"description\": \"3号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"tableField\": \"M40081\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_06\",\n" +
                "    \"description\": \"3号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40083\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_07\",\n" +
                "    \"description\": \"3号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"tableField\": \"M40085\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_08\",\n" +
                "    \"description\": \"3号污染烟气排放HF(mg/m³)\",\n" +
                "    \"tableField\": \"M40087\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_09\",\n" +
                "    \"description\": \"3号污染烟气排放CO(mg/m³)\",\n" +
                "    \"tableField\": \"M40089\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_10\",\n" +
                "    \"description\": \"3号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"tableField\": \"M40091\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_11\",\n" +
                "    \"description\": \"3号污染烟气排放NO(mg/m³)\",\n" +
                "    \"tableField\": \"M40093\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0103_0301_12\",\n" +
                "    \"description\": \"3号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40095\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_01\",\n" +
                "    \"description\": \"4号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"tableField\": \"M40097\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_02\",\n" +
                "    \"description\": \"4号污染烟气排放烟温(℃)\",\n" +
                "    \"tableField\": \"M40099\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_03\",\n" +
                "    \"description\": \"4号污染烟气排放烟压(KPa)\",\n" +
                "    \"tableField\": \"M40101\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_04\",\n" +
                "    \"description\": \"4号污染烟气排放O2(%)\",\n" +
                "    \"tableField\": \"M40103\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_05\",\n" +
                "    \"description\": \"4号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"tableField\": \"M40105\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_06\",\n" +
                "    \"description\": \"4号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40107\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_07\",\n" +
                "    \"description\": \"4号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"tableField\": \"M40109\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_08\",\n" +
                "    \"description\": \"4号污染烟气排放HF(mg/m³)\",\n" +
                "    \"tableField\": \"M40111\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_09\",\n" +
                "    \"description\": \"4号污染烟气排放CO(mg/m³)\",\n" +
                "    \"tableField\": \"M40113\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_10\",\n" +
                "    \"description\": \"4号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"tableField\": \"M40115\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_11\",\n" +
                "    \"description\": \"4号污染烟气排放NO(mg/m³)\",\n" +
                "    \"tableField\": \"M40117\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0104_0301_12\",\n" +
                "    \"description\": \"4号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"tableField\": \"M40119\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0301_0301_01\",\n" +
                "    \"description\": \"污染废水排放流量(m³/h)\",\n" +
                "    \"tableField\": \"M40121\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0301_0301_02\",\n" +
                "    \"description\": \"污染废水排放COD(mg/L)\",\n" +
                "    \"tableField\": \"M40123\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0301_0301_03\",\n" +
                "    \"description\": \"污染废水排放PH(ph)\",\n" +
                "    \"tableField\": \"M40125\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_01_0301_0301_04\",\n" +
                "    \"description\": \"污染废水排放氨氮(mg/L)\",\n" +
                "    \"tableField\": \"M40127\"\n" +
                "  }\n" +
                "]");
        String template = "焚烧厂 => 传感器 => 遥测消息服务 => data-manager【%s类，输出字段：%s\n" +
                "】）=> 达梦数据库（dm_prod_sysdba:sysdba.%s）=> 数据管理平台 => 数据仓库（【dm_prod_sysdba:sysdba.%s对应的value值】）=> 数据服务\n" +
                "\n" +
                "焚烧厂 => 传感器 => 遥测消息服务 => data-manager【%s类，输出字段：%s\n" +
                "】）=>ETL中间件（emqx topic: %s】）=》物联网数据网关 => 物联网平台（设备 -》%s -》最新遥测数据-》%s）";
        for (JSONObject x : array.toJavaList(JSONObject.class)) {
            String one = x.getString("tableField");
            String two = x.getString("description");
            String three = template.formatted(
                    getString("FSC1Scheduler"),
                    getString(x.getString("fieldName")),
                    getString("lg_fsc1." + x.getString("tableField")),
                    getString("LG_FSC1_LATEST.key =='" + x.getString("description") + "'"),
                    getString("FSC1Scheduler"),
                    getString(x.getString("fieldName")),
                    getString("/v1/fsc1/telemetry"),
                    getString("焚烧厂1期"),
                    getString(x.getString("description")));
            all.add(Arrays.asList(one, two, three));
        }

    }

    public static void two() {
        JSONArray array = JSONArray.parseArray("[\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0101_01\",\n" +
                "    \"description\": \"#1焚烧线启停状态\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0101_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0102_01\",\n" +
                "    \"description\": \"#2焚烧线启停状态\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0102_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0103_01\",\n" +
                "    \"description\": \"#3焚烧线启停状态\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0103_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0104_01\",\n" +
                "    \"description\": \"#4焚烧线启停状态\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0104_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0101_02\",\n" +
                "    \"description\": \"#1焚烧炉炉温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0101_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0102_02\",\n" +
                "    \"description\": \"#2焚烧炉炉温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0102_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0103_02\",\n" +
                "    \"description\": \"#3焚烧炉炉温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0103_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0104_02\",\n" +
                "    \"description\": \"#4焚烧炉炉温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0104_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0201_01\",\n" +
                "    \"description\": \"#1引风机转速(rmp)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0201_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0202_01\",\n" +
                "    \"description\": \"#2引风机转速(rmp)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0202_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0203_01\",\n" +
                "    \"description\": \"#3引风机转速(rmp)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0203_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0204_01\",\n" +
                "    \"description\": \"#4引风机转速(rmp)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0204_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0201_0101_02\",\n" +
                "    \"description\": \"#1发电机的功率(MW)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0201_0101_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0202_0102_02\",\n" +
                "    \"description\": \"#2发电机的功率(MW)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0202_0102_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0203_0103_02\",\n" +
                "    \"description\": \"#3发电机的功率(MW)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0203_0103_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_01\",\n" +
                "    \"description\": \"1号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_02\",\n" +
                "    \"description\": \"1号污染烟气排放烟温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_03\",\n" +
                "    \"description\": \"1号污染烟气排放烟压(KPa)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_03\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_04\",\n" +
                "    \"description\": \"1号污染烟气排放O2(%)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_04\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_05\",\n" +
                "    \"description\": \"1号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_05\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_06\",\n" +
                "    \"description\": \"1号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_06\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_07\",\n" +
                "    \"description\": \"1号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_07\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_08\",\n" +
                "    \"description\": \"1号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_08\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_09\",\n" +
                "    \"description\": \"1号污染烟气排放HF(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_09\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_10\",\n" +
                "    \"description\": \"1号污染烟气排放CO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_10\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_11\",\n" +
                "    \"description\": \"1号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_11\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_12\",\n" +
                "    \"description\": \"1号污染烟气排放NH3(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_12\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_13\",\n" +
                "    \"description\": \"1号污染烟气排放NO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_13\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0101_0301_14\",\n" +
                "    \"description\": \"1号污染烟气排放NO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0101_0301_14\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_01\",\n" +
                "    \"description\": \"2号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_02\",\n" +
                "    \"description\": \"2号污染烟气排放烟温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_03\",\n" +
                "    \"description\": \"2号污染烟气排放烟压(KPa)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_03\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_04\",\n" +
                "    \"description\": \"2号污染烟气排放O2(%)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_04\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_05\",\n" +
                "    \"description\": \"2号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_05\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_06\",\n" +
                "    \"description\": \"2号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_06\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_07\",\n" +
                "    \"description\": \"2号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_07\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_08\",\n" +
                "    \"description\": \"2号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_08\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_09\",\n" +
                "    \"description\": \"2号污染烟气排放HF(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_09\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_10\",\n" +
                "    \"description\": \"2号污染烟气排放CO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_10\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_11\",\n" +
                "    \"description\": \"2号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_11\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_12\",\n" +
                "    \"description\": \"2号污染烟气排放NH3(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_12\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_13\",\n" +
                "    \"description\": \"2号污染烟气排放NO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_13\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0102_0301_14\",\n" +
                "    \"description\": \"2号污染烟气排放NO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0102_0301_14\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_01\",\n" +
                "    \"description\": \"3号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_02\",\n" +
                "    \"description\": \"3号污染烟气排放烟温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_03\",\n" +
                "    \"description\": \"3号污染烟气排放烟压(KPa)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_03\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_04\",\n" +
                "    \"description\": \"3号污染烟气排放O2(%)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_04\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_05\",\n" +
                "    \"description\": \"3号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_05\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_06\",\n" +
                "    \"description\": \"3号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_06\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_07\",\n" +
                "    \"description\": \"3号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_07\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_08\",\n" +
                "    \"description\": \"3号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_08\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_09\",\n" +
                "    \"description\": \"3号污染烟气排放HF(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_09\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_10\",\n" +
                "    \"description\": \"3号污染烟气排放CO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_10\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_11\",\n" +
                "    \"description\": \"3号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_11\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_12\",\n" +
                "    \"description\": \"3号污染烟气排放NH3(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_12\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_13\",\n" +
                "    \"description\": \"3号污染烟气排放NO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_13\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0103_0301_14\",\n" +
                "    \"description\": \"3号污染烟气排放NO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0103_0301_14\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_01\",\n" +
                "    \"description\": \"4号污染烟气排放流量(KNm³/h)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_02\",\n" +
                "    \"description\": \"4号污染烟气排放烟温(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_03\",\n" +
                "    \"description\": \"4号污染烟气排放烟压(KPa)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_03\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_04\",\n" +
                "    \"description\": \"4号污染烟气排放O2(%)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_04\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_05\",\n" +
                "    \"description\": \"4号污染烟气排放CO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_05\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_06\",\n" +
                "    \"description\": \"4号污染烟气排放HCL(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_06\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_07\",\n" +
                "    \"description\": \"4号污染烟气排放SO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_07\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_08\",\n" +
                "    \"description\": \"4号污染烟气排放NOX(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_08\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_09\",\n" +
                "    \"description\": \"4号污染烟气排放HF(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_09\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_10\",\n" +
                "    \"description\": \"4号污染烟气排放CO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_10\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_11\",\n" +
                "    \"description\": \"4号污染烟气排放粉尘(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_11\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_12\",\n" +
                "    \"description\": \"4号污染烟气排放NH3(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_12\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_13\",\n" +
                "    \"description\": \"4号污染烟气排放NO(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_13\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0104_0301_14\",\n" +
                "    \"description\": \"4号污染烟气排放NO2(mg/m³)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0104_0301_14\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0301_0301_01\",\n" +
                "    \"description\": \"污染废水排放流量(m³/h)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0301_0301_01\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0301_0301_02\",\n" +
                "    \"description\": \"污染废水排放COD(mg/L)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0301_0301_02\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0301_0301_03\",\n" +
                "    \"description\": \"污染废水排放温度(℃)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0301_0301_03\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0301_0301_04\",\n" +
                "    \"description\": \"污染废水排放PH(ph)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0301_0301_04\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"fieldName\": \"DPT_FS00_02_0301_0301_05\",\n" +
                "    \"description\": \"污染废水排放氨氮(mg/L)\",\n" +
                "    \"columnName\": \"DPT_FS00_02_0301_0301_05\"\n" +
                "  }\n" +
                "]");
        String template = "焚烧厂 => 传感器 => 遥测消息服务 => data-manager【%s类，输出字段：%s\n" +
                "】）=> 达梦数据库（dm_prod_sysdba:sysdba.%s）=> 数据管理平台 => 数据仓库（【dm_prod_sysdba:sysdba.%s对应的value值】）=> 数据服务\n" +
                "\n" +
                "焚烧厂 => 传感器 => 遥测消息服务 => data-manager【%s类，输出字段：%s\n" +
                "】）=>ETL中间件（emqx topic: %s】）=》物联网数据网关 => 物联网平台（设备 -》%s -》最新遥测数据-》%s）";
        for (JSONObject x : array.toJavaList(JSONObject.class)) {
            String one = x.getString("columnName");
            String two = x.getString("description");
            String three = template.formatted(
                    getString("FSC2Scheduler"),
                    getString(x.getString("fieldName")),
                    getString("lg_fsc2." + x.getString("columnName")),
                    getString("LG_FSC2_LATEST.key =='" + x.getString("description") + "'"),
                    getString("FSC2Scheduler"),
                    getString(x.getString("fieldName")),
                    getString("/v1/fsc2/telemetry"),
                    getString("焚烧厂2期"),
                    getString(x.getString("description")));
            all.add(Arrays.asList(one, two, three));
        }
    }

    private static String getString(String s) {
        return s;
    }
}
