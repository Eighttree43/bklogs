package com.eighttree.bklogs.util.word;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Word001
 *
 * @author zhangzihang
 * @since 2023-11-17 15:53
 */
public class Word001 {
    public static void main(String[] args) {
        JSONObject apiJson = JSONUtil.readJSONObject(FileUtil.file("E:\\tttttt\\123.json"), StandardCharsets.UTF_8);
        getApi(apiJson);
        getSchemas("CommonResultString", apiJson);
    }

    private static void getApi(JSONObject apiJson) {
        List<Map<String, String>> apis = new ArrayList<>();
        for (Map.Entry<String, Object> x : apiJson.getJSONObject("paths").entrySet()) {
            Map<String, String> map = new HashMap<>();
            map.put("Path", x.getKey());
            JSONObject request = null;
            for (Map.Entry<String, Object> y : JSONUtil.parseObj(x.getValue()).entrySet()) {
                map.put("Method", y.getKey());
                request = JSONUtil.parseObj(y.getValue());
            }
            if (request != null) {
                map.put("tags", request.get("tags").toString());
                map.put("summary", request.get("summary").toString());
                //获取请求参数
                JSONArray jsonArray = request.getJSONArray("parameters");
                request.getJSONObject("requestBody");

                //获取返回参数

            }
            apis.add(map);
        }
    }

    private static List<List<String>> getSchemas(String s, JSONObject apiJson) {
        List<List<String>> result = new ArrayList<>();
        if ("CommonResultString".equals(s)) {
            result.add(Arrays.asList("code", "", "integer(int32)"));
            result.add(Arrays.asList("data", "", "integer(int32)"));
            result.add(Arrays.asList("msg", "", "string"));
        }


        for (Map.Entry<String, Object> x : apiJson.getJSONObject("components").getJSONObject("schemas").entrySet()) {
            if (x.getKey().equals(s)) {

            }
        }
        return result;
    }
}
