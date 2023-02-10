package com.eighttree.bklogs.user.controller;


import cn.dev33.satoken.stp.StpUtil;
import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.user.service.UserAuthService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * (UserAuth)表控制层
 *
 * @author zzh
 * @since 2023-02-10 17:08:08
 */
@Slf4j
@RestController
@Api(tags = "用户控制")
@RequestMapping("/api/userAuth")
public class UserAuthController {
    /**
     * 服务对象
     */
    @Resource
    private UserAuthService userAuthService;

    @ApiOperation("登录")
    @GetMapping("/login")
    public Result<?> login() {
        log.debug("用户登录");
        StpUtil.login(123456);
        Map<String, String> map = new HashMap<>(2);
        map.put("token", StpUtil.getTokenValue());
        return Result.success(map);
    }
}

