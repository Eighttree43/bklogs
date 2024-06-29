package com.eighttree.bklogs.util.json;

import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.io.File;

/**
 * Json002
 *
 * @author zhangzihang
 * @since 2024-05-16 10:38
 */
public class Json002 {
    public static void main(String[] args) {
        File file = new File("E:\\tttttt\\1234.json");
        String string = FileUtil.readString(file, "UTF-8");
        JSONObject json = JSON.parseObject(string);
        JSONArray array = (JSONArray) json.get("cells");
        System.out.println(string);
    }
}
