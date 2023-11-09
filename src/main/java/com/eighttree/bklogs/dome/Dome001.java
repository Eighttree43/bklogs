package com.eighttree.bklogs.dome;

import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Dome001
 *
 * @author zhangzihang
 * @since 2023-08-30 17:06
 */
public class Dome001 {
    public static void main(String[] args) {
        String s = "代办事宜表（zt_todo）\n" +
                "产品表（zt_product）\n" +
                "产品计划表（zt_productplan）\n" +
                "需求表（zt_story）\n" +
                "需求描述表（zt_storyspec）\n" +
                "需求阶段表（zt_storystage）\n" +
                "产品发布表（zt_release）\n" +
                "产品分支表（zt_branch）\n" +
                "项目表（zt_project）\n" +
                "产品项目关联表（zt_projectproduct）\n" +
                "项目关联需求表（zt_projectstory）\n" +
                "任务表（zt_task）\n" +
                "燃尽图表（zt_burn）\n" +
                "项目团队表（zt_team）\n" +
                "项目版本表（zt_build）\n" +
                "项目任务工时表（zt_taskestimate）\n" +
                "自定义文档库表（zt_doclib）\n" +
                "文档表（zt_doc）\n" +
                "文档内容表（zt_doccontent）\n" +
                "用户表（zt_user）\n" +
                "分组表（zt_group）\n" +
                "用户分组关联表（zt_usergroup）\n" +
                "分组权限表（zt_grouppriv）\n" +
                "部门表（zt_dept）\n" +
                "用户自定义查询表（zt_userquery）\n" +
                "用户自定义模板表（zt_usertpl）\n" +
                "用户联系人表（zt_usercontact）\n" +
                "公司信息表（zt_company）\n" +
                "系统日志表（zt_action）\n" +
                "定时任务表（zt_cron）\n" +
                "插件表（zt_extension）\n" +
                "操作历史表（zt_history）\n" +
                "语义定义表（zt_lang）\n" +
                "模块表（zt_module）\n" +
                "日志表（zt_effort）\n" +
                "应用表（zt_entry）\n" +
                "接口日志表（zt_log）\n" +
                "邮件列队表（zt_mailqueue）\n" +
                "提醒信息表（zt_notify）\n" +
                "积分表（zt_score）\n" +
                "附件表（zt_file）\n" +
                "区块表（zt_block）\n" +
                "系统配置表（zt_config）\n" +
                "Webhook表（zt_webhook）\n" +
                "问题表（zt_bug）\n" +
                "用例表（zt_case）\n" +
                "用例步骤表（zt_casestep）\n" +
                "测试任务表（zt_testtask）\n" +
                "用例执行情况表（zt_testrun）\n" +
                "用例执行结果表（zt_testresult）\n" +
                "测试套件表（zt_testsuite）\n" +
                "套件用例表（zt_suitecase）\n" +
                "测试报告表（zt_testreport）";
        String[] a = s.split("\n");
        List<List<String>> ll = new ArrayList<>();

        for (String s1 : a) {
            String[] a1 = s1.split("（");
            ll.add(Arrays.asList(a1[0], a1[1].replace("）", "")));
        }

        ExcelWriter writer = ExcelUtil.getWriter("E:\\tttttt\\123.xlsx");
        writer.write(ll);
        writer.close();
    }
}
