package com.eighttree.bklogs.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import org.springframework.stereotype.Service;

/**
 * GitUtil 类
 *
 * @author Eighttree
 * @since 2023/4/3 10:32
 */
@Service
public class GitUtil {
    private void handle() {
        String token = "u8QVC-L4jedRkZ1DdysX";
        String url = "http://192.168.166.119/api/v4";
        HttpResponse response = HttpRequest.get(url + "application/settings")
                .header("PRIVATE-TOKEN", token)
                .execute();
        System.out.println(response);
    }

    public static void main(String[] args) {
        GitUtil g = new GitUtil();
        g.handle();
    }
}
