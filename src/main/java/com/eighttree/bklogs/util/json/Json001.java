package com.eighttree.bklogs.util.json;

import cn.hutool.core.util.ObjUtil;
import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Json001
 *
 * @author zhangzihang
 * @since 2024-05-06 15:01
 */
public class Json001 {
    static Map<String, String> map = new HashMap<>();

    public static void main(String[] args) throws Exception {
        abc();
    }

    private static void abc() throws Exception {
        File file = new File("E:\\tttttt\\en.json");
        ObjectMapper objectMapper = new ObjectMapper();
        Map<Object, Object> map = objectMapper.readValue(file, Map.class);
        map(map);
        JSONObject json = new JSONObject(map);
        System.out.println(json);


    }

    private static void map(Map<Object, Object> map) {
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                map((Map<Object, Object>) entry.getValue());
            } else if (entry.getValue() instanceof List) {
                list((List<Object>) entry.getValue());
            } else if (entry.getValue() instanceof String) {
                object(entry.getValue());
//                map.put(entry.getKey(), object(entry.getValue()));
            }
        }
    }

    private static void list(List<Object> list) {
        for (Object o : list) {
            if (o instanceof Map) {
                map((Map<Object, Object>) o);
            } else if (o instanceof List) {
                list((List<Object>) o);
            } else if (o instanceof String) {
                object(o);
//                list.set(list.indexOf(o), object(o));
            }
        }
    }

    private static void object(Object o) {
        if (!ObjUtil.isEmpty(o) && !o.toString().contains("[ICON]")) {
            map.put(o.toString(), "");
        }

    }
}
