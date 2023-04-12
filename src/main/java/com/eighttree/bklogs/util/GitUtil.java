package com.eighttree.bklogs.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.stereotype.Service;

import java.util.HashMap;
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
        map.put("username", "testtest");
        map.put("name", "123trtv");
        map.put("email", "13126723@qq.com");
        map.put("password", "testtest@zdx2023");

        map.put("external", "false");
        //username
        map.put("extern_uid", "testtest");
        map.put("provider", "cas3");
        map.put("skip_confirmation", "true");

        JSONObject jo =  JSONObject.from(map);
        String str = jo.toString();

        HttpResponse response = HttpRequest.post(K_URL + "/users")
                .header("PRIVATE-TOKEN",K_TOKEN)
                .body(str)
                .execute();
        System.out.println(response.body());
    }
    private void listUsers(){
        HttpResponse response = HttpRequest.get(Y_URL + "/users?search=123trtv")
                .header("PRIVATE-TOKEN",Y_TOKEN)
                .execute();
        System.out.println(response);
    }

    public static void main(String[] args) {
        GitUtil g = new GitUtil();
        g.createUser();
    }
}
