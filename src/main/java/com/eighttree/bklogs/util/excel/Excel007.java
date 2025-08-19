package com.eighttree.bklogs.util.excel;

import cn.hutool.core.io.FileUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Excel007
 *
 * @author zhangzihang
 * @since 2025-07-10 16:57
 */
public class Excel007 {
    public static void main(String[] args) {
        old();
    }

    private static void yangpuNew() {
        Map<String, Integer> map = new HashMap<>();
        int total = 0;
        String s = FileUtil.readString("C:\\Users\\43126\\AppData\\Roaming\\JetBrains\\IntelliJIdea2025.1\\scratches\\scratch_2.json", StandardCharsets.UTF_8);
        JSONArray array = JSONUtil.parseArray(s);
        for (Object one : array) {
            JSONObject jsonObject = JSONUtil.parseObj(one);
            String name = jsonObject.get("name").toString();
            int count = jsonObject.getInt("totalCount");
            map.put(name, count);
            total += count;
        }
        System.out.println(JSONUtil.parseObj(map));
        System.out.println(total);
    }

    private static void old() {
        Map<String, Integer> map = new HashMap<>();
        int total = 0;
        int err = 0;
        ExcelReader reader = ExcelUtil.getReader("C:\\AAA\\tttttt\\原视频.xlsx");
        List<List<Object>> all = reader.read();
        for (List<Object> one : all) {
            try {
                JSONObject jsonObject = JSONUtil.parseObj(one.get(7).toString());
                String name = jsonObject.get("组名").toString();
                if (map.containsKey(name)) {
                    map.put(name, map.get(name) + 1);
                } else {
                    map.put(name, 1);
                }
                total++;
            } catch (Exception ignored) {
                System.out.println(one);
                err++;
            }
        }
        System.out.println(JSONUtil.parseObj(map));
        System.out.println(total);
        System.out.println(err);

        List<String> list = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList();
        list = list.stream().sorted().toList();
        System.out.println(list);
    }

    private static void duiBi() {
        List<JSONObject> list = new ArrayList<>();
        String s = FileUtil.readString("C:\\Users\\43126\\AppData\\Roaming\\JetBrains\\IntelliJIdea2025.1\\scratches\\video_tree.json", StandardCharsets.UTF_8);
        JSONArray array = JSONUtil.parseArray(s);
        duiBi1(array, list);

    }

    private static void duiBi1(JSONArray array, List<JSONObject> list) {
        for (Object one : array) {
            JSONObject jsonObject = JSONUtil.parseObj(one);
            if (jsonObject.containsKey("children1")) {
                duiBi1(jsonObject.getJSONArray("children1"), list);
            } else {
                list.add(jsonObject);
            }
        }
    }
}
