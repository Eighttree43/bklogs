package com.eighttree.bklogs.user.controller;


import com.eighttree.bklogs.common.util.Result;
import com.eighttree.bklogs.common.util.UserUtils;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import com.eighttree.bklogs.user.entity.UserAuth;
import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.web.bind.annotation.GetMapping;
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
@RequestMapping("web/user")
public class UserAuthController {
    /**
     * 服务对象
     */
    @Resource
    private UserAuthService userAuthService;

    public Result<Object> register(UserAuth userAuth){
        try {

        }catch (Exception e){

        }
        return Result.ok("注册成功");
    }
    @GetMapping("/hello")
    public Result<Object> hello(String s) {
        UserDetailDTO user = UserUtils.getLoginUser();
        return Result.ok(user.getUsername() + "说：" + s);
    }

    @GetMapping("/word")
    public Result<Object> word(String s) {
        UserDetailDTO user = UserUtils.getLoginUser();
        return Result.ok(user.getUsername() + "说：" + s);
    }
}

