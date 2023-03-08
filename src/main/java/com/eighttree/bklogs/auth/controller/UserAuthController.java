package com.eighttree.bklogs.auth.controller;


import com.eighttree.bklogs.auth.service.UserAuthService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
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
}

