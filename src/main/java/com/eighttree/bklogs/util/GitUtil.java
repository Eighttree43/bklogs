package com.eighttree.bklogs.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * GitUtil 类
 *
 * @author Eighttree
 * @since 2023/4/3 10:32
 */
@Service
public class GitUtil {
    private final static String K_TOKEN = "u8QVC-L4jedRkZ1DdysX";
    private final static String Y_TOKEN = "QrFEahU8kZ68vEBrMrNV";
    private final static String C_TOKEN = "UL1A6a-uWV4tKTWuUoj4";
    private final static String K_URL = "http://192.168.166.119/api/v4";
    private final static String Y_URL = "http://192.168.184.25/api/v4";
    private final static String C_URL = "http://192.168.31.133/api/v4";

    private void handle() {
        HttpResponse response = HttpRequest.get(K_URL + "application/settings")
                .header("PRIVATE-TOKEN", K_TOKEN)
                .execute();
        System.out.println(response);
    }

    private void createUser() {
        Map<String, String> map = new HashMap<>();
        map.put("username", "zzhcs3");
        map.put("name", "zzhcs3");
        map.put("email", "zzhcs3@zzh.com");
        map.put("password", "zzh123123.");

        map.put("external", "false");
        //username
        map.put("extern_uid", "zzhcs3");
        map.put("provider", "cas3");
        map.put("skip_confirmation", "true");

        JSONObject jo = JSONObject.from(map);
        String str = jo.toString();

        HttpResponse response = HttpRequest.post(K_URL + "/users")
                .header("PRIVATE-TOKEN", K_TOKEN)
                .body(str)
                .execute();
        System.out.println(response.body());
    }

    private void listUsers() {
        HttpResponse response = HttpRequest.get(Y_URL + "/users?search=123trtv")
                .header("PRIVATE-TOKEN", Y_TOKEN)
                .execute();
        System.out.println(response);
    }

    public static void main(String[] args) {
        tong();
    }

    /**
     * 统计代码行数
     */
    private static void tong() {
        String topGroupId = "2310";
        List<String> groupIds = new ArrayList<>();
        getAllGroup(topGroupId, groupIds);
        System.out.println(groupIds);
    }

    private static void getAllGroup(String groupId, List<String> groupIds) {
        HttpResponse response = HttpRequest.get(Y_URL + "/groups/" + groupId + "/subgroups")
                .header("PRIVATE-TOKEN", Y_TOKEN)
                .execute();
        String body = response.body();
        JSONArray array = JSONArray.parseArray(body);
        if (array != null && !array.isEmpty()) {
            for (Object o : array) {
                JSONObject group = JSONObject.from(o);
                getAllGroup(group.getString("id"), groupIds);
            }
        }
        groupIds.add(groupId);
    }
}
