package com.eighttree.bklogs.auth.controller;


import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.UserAuthService;
import com.eighttree.bklogs.common.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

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
    public Result<?> login(String username, String password) {
        log.debug("====用户 {} 登录====", username);
        userAuthService.login(new UserAuth(username, password));
        return Result.ok();
    }
}

