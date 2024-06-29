package com.eighttree.bklogs.dome;

import cn.hutool.core.util.IdUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpUtil;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.UserAuthService;
import com.eighttree.bklogs.auth.util.UserAuthUtil;
import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.redis.service.RedisService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 请求测试接口
 *
 * @author zzh
 * @since 2023-02-10 17:08:08
 */
@Slf4j
@RestController
@Api(tags = "请求测试接口")
@RequestMapping("/api/dome")
public class DomeController {
    @Resource
    private UserAuthService userAuthService;
    @Resource
    private RedisService<String> redisService;

    public void dome() {
        redisService.set("关键字", "值");

        redisService.set("关键字", "修改值");

        redisService.get("关键字");

        redisService.delete("关键字");
    }

    @GetMapping("/authorize")
    public void authorize(String redirect_uri) {
        String code = IdUtil.fastSimpleUUID();
        redisService.set("code:" + code, "1", 30, TimeUnit.MINUTES);
        redirect_uri = redirect_uri + "?code=" + code + "&type=10";
        HttpRequest request = HttpUtil.createGet(redirect_uri);
        request.execute();
    }

    @GetMapping("/token")
    public Result<Map<String, String>> token(String code) {
        if (redisService.hasKey("code:" + code)) {
            String token = userAuthService.login(new UserAuth("zhangzihang", "431267212"));
            Map<String, String> map = new HashMap<>();
            map.put("token", "Bearer " + token);
            return Result.ok(map);
        } else {
            return Result.error("code不正确或已过期");
        }

    }

    @GetMapping("/user")
    public Result<Map<String, Object>> user() {
        Map<String, Object> map = new HashMap<>();
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        map.put("id", userAuth.getId());
        map.put("name", userAuth.getUsername());
        map.put("mobile", "17719972282");
        return Result.ok(map);
    }
}
