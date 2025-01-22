package com.eighttree.bklogs.util.json;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * OpenAPI 文件解析
 *
 * @author zhangzihang
 * @since 2025-01-13 15:52
 */
public class Json003 {
    public static void main(String[] args) {
        String sql = "INSERT INTO `job_menu_interface` (`menu_id`, `url`, `request_method`, `create_time`, `is_delete`) VALUES (201, '%s', '%s', NULL, 1);";
        JSONObject jsonObject = JSONUtil.readJSONObject(new File("C:\\Users\\43126\\Downloads\\实时开发.openapi.json"), StandardCharsets.UTF_8);
        JSONObject paths = jsonObject.getJSONObject("paths");
        for (Map.Entry<String, Object> entry : paths.entrySet()) {
            String path = entry.getKey();
            JSONObject pathMethods = (JSONObject) entry.getValue();
            for (String method : pathMethods.keySet()) {
                System.out.printf((sql) + "%n", path, method);
            }
        }
    }
}
