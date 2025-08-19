package com.eighttree.bklogs.dome;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * Dome006
 *
 * @author zhangzihang
 * @since 2025-05-15 14:05
 */
public class Dome006 {
    public static void main(String[] args) {
        String tm = "('%s', '%s', '0', '%s', '%s', '%s', '%s', '%s', '%s', '%s', b'0', b'0', b'%s', '%s', '%s', '%s', NULL, NULL, NULL, NULL),";
        JSONArray json = JSONArray.parseArray(s);
        for (int i = 0; i < json.size(); i++) {
            JSONObject o = json.getJSONObject(i);
            System.out.print(o.get("menuId")+",");
//            System.out.printf((tm) + "%n",
//                    o.get("menuId"),
//                    o.get("pid"),
//                    o.get("type"),
//                    o.get("title"),
//                    o.get("name"),
//                    o.get("component"),
//                    o.get("menuSort"),
//                    o.get("icon"),
//                    o.get("path"),
//                    Objects.equals(o.get("hidden").toString(), "true") ? 1 : 0,
//                    o.get("permission"),
//                    o.get("isPlugin"),
//                    o.get("noLayout")
//            );
        }

    }


    private final static String s = "[\n" +
            "  {\n" +
            "    \"path\": \"role\",\n" +
            "    \"component\": \"SystemRole\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-role\",\n" +
            "    \"title\": \"角色管理\",\n" +
            "    \"icon\": \"role\",\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 5,\n" +
            "    \"permission\": \"role:read\",\n" +
            "    \"hidden\": false,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 2,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"dept\",\n" +
            "    \"component\": \"system/dept/index\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-dept\",\n" +
            "    \"title\": \"组织管理\",\n" +
            "    \"icon\": \"dept\",\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 4,\n" +
            "    \"permission\": \"dept:read\",\n" +
            "    \"hidden\": false,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 3,\n" +
            "    \"isPlugin\": false,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"system-auth\",\n" +
            "    \"component\": \"system/auth/index\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-auth\",\n" +
            "    \"title\": \"权限管理\",\n" +
            "    \"icon\": \"password\",\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 41,\n" +
            "    \"permission\": \"auth:read\",\n" +
            "    \"hidden\": false,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 4,\n" +
            "    \"isPlugin\": false,\n" +
            "    \"noLayout\": true,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"emailtask\",\n" +
            "    \"component\": \"EmailTask\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"sys-task-email\",\n" +
            "    \"title\": \"定时报告\",\n" +
            "    \"icon\": \"email-task\",\n" +
            "    \"pid\": 60,\n" +
            "    \"menuId\": 61,\n" +
            "    \"permission\": \"task-email:read\",\n" +
            "    \"hidden\": false,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 1002,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"dept-form\",\n" +
            "    \"component\": \"system/dept/form\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-dept-form\",\n" +
            "    \"title\": \"组织表单\",\n" +
            "    \"icon\": null,\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 37,\n" +
            "    \"permission\": null,\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 999,\n" +
            "    \"isPlugin\": false,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"role-form\",\n" +
            "    \"component\": \"SystemRoleForm\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-role-form\",\n" +
            "    \"title\": \"角色表单\",\n" +
            "    \"icon\": null,\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 38,\n" +
            "    \"permission\": null,\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 999,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"emailtask-form\",\n" +
            "    \"component\": \"EmailTaskForm\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"sys-task-email-form\",\n" +
            "    \"title\": \"报告信息\",\n" +
            "    \"icon\": \"task\",\n" +
            "    \"pid\": 1,\n" +
            "    \"menuId\": 62,\n" +
            "    \"permission\": \"task-email:read\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 1003,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"/ukey\",\n" +
            "    \"component\": \"SystemUkey\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"system-ukey\",\n" +
            "    \"title\": \"用户key\",\n" +
            "    \"icon\": \"ukey\",\n" +
            "    \"pid\": 0,\n" +
            "    \"menuId\": 70,\n" +
            "    \"permission\": \"\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 1002,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"创建角色\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 5,\n" +
            "    \"menuId\": 21,\n" +
            "    \"permission\": \"role:add\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"删除角色\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 5,\n" +
            "    \"menuId\": 22,\n" +
            "    \"permission\": \"role:del\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"修改角色\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 5,\n" +
            "    \"menuId\": 23,\n" +
            "    \"permission\": \"role:edit\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"创建组织\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 4,\n" +
            "    \"menuId\": 18,\n" +
            "    \"permission\": \"dept:add\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"删除组织\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 4,\n" +
            "    \"menuId\": 19,\n" +
            "    \"permission\": \"dept:del\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"修改组织\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 4,\n" +
            "    \"menuId\": 20,\n" +
            "    \"permission\": \"dept:edit\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"创建报告\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 61,\n" +
            "    \"menuId\": 63,\n" +
            "    \"permission\": \"task-email:add\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"删除报告\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 61,\n" +
            "    \"menuId\": 64,\n" +
            "    \"permission\": \"task-email:del\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  },\n" +
            "  {\n" +
            "    \"path\": \"\",\n" +
            "    \"component\": \"\",\n" +
            "    \"redirect\": null,\n" +
            "    \"name\": \"\",\n" +
            "    \"title\": \"编辑报告\",\n" +
            "    \"icon\": \"\",\n" +
            "    \"pid\": 61,\n" +
            "    \"menuId\": 65,\n" +
            "    \"permission\": \"task-email:edit\",\n" +
            "    \"hidden\": true,\n" +
            "    \"type\": 1,\n" +
            "    \"menuSort\": 12000,\n" +
            "    \"isPlugin\": true,\n" +
            "    \"noLayout\": false,\n" +
            "    \"children\": null\n" +
            "  }\n" +
            "]";

}
