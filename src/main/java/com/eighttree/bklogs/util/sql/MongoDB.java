package com.eighttree.bklogs.util.sql;

import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.eighttree.bklogs.util.baidu.BaiduFanYiUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Sheet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * MongoDB
 *
 * @author zhangzihang
 * @since 2024-03-19 11:37
 */
@Slf4j
public class MongoDB {
    public static void main(String[] args) {
        ExcelReader reader = ExcelUtil.getReader("E:\\tttttt\\翼开发.xlsx");
        List<Sheet> sheets = reader.getSheets();
        List<List<String>> tableList = new ArrayList<>();
        log.info("从文件中获取表信息");
        for (Sheet sheet : sheets) {
            String tableName = sheet.getSheetName();
            tableList.add(Collections.singletonList(tableName));
            try (ExcelReader sheetReader = new ExcelReader(sheet);) {
                List<Object> first = sheetReader.readRow(0);
                for (int i = 0; i < first.size(); i++) {
                    String remarks = one(first.get(i).toString());
                    tableList.add(Arrays.asList(String.valueOf(i + 1), remarks, first.get(i).toString(), "String"));
                }
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        log.info("写出到文件中...");
        ExcelWriter writer = ExcelUtil.getWriter("E:\\tttttt\\翼开发1.xlsx");
        writer.write(tableList);
        writer.close();
        log.info("执行完成！");
    }

    private static String one(String s) {
        switch (s) {
            case "_id":
                return "主键";
            case "_class":
                return "根类";
            case "createdAt":
                return "创建时间";
            case "updatedAt":
                return "更新时间";
            case "createdBy":
                return "创建人";
            case "updatedBy":
                return "更新人";
            case "modifiedBy":
                return "修改人";
            case "deleted":
                return "删除状态";
            case "deletedAt":
                return "删除时间";
            case "policies":
                return "规则";
            case "tenantId":
                return "租户ID";
            case "userId":
                return "用户ID";
            case "icon":
                return "图标";
            default:
                try {
                    return BaiduFanYiUtil.toFanYi(s);
                } catch (Exception e) {
                    log.error(e.getMessage());
                    return "";
                }
        }
    }
}
