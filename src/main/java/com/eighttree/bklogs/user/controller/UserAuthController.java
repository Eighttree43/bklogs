package com.eighttree.bklogs.user.controller;


import com.eighttree.bklogs.common.util.ApiResult;
import com.eighttree.bklogs.common.util.CommonResult;
import com.eighttree.bklogs.common.util.UserUtils;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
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
public class UserAuthController extends ApiResult {
    /**
     * 服务对象
     */
    @Resource
    private UserAuthService userAuthService;

    @GetMapping("/hello")
    public CommonResult<String> hello(String s) {
        UserDetailDTO user = UserUtils.getLoginUser();
        return success(user.getUsername() + "说：" + s);
    }

    @GetMapping("/word")
    public CommonResult<String> word(String s) {
        UserDetailDTO user = UserUtils.getLoginUser();
        return success(user.getUsername() + "说：" + s);
    }
}

