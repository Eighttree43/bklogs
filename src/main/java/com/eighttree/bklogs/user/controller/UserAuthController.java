package com.eighttree.bklogs.user.controller;


import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
/**
 * (user_auth)表控制层
 *
 * @author Eighttree
 * @since 2022-08-12 10:47:05
 */
@RestController
@RequestMapping("userAuth")
public class UserAuthController {
    /**
     * 服务对象
     */
    @Resource
    private UserAuthService userAuthService;
}

