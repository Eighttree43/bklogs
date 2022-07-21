package com.eighttree.bklogs.user.controller;

import com.eighttree.bklogs.user.entity.User;
import com.eighttree.bklogs.user.service.UserService;
import com.eighttree.common.util.ApiResult;
import com.eighttree.common.util.CommonResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * (User)表控制层
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:53
 */
@RestController
@RequestMapping("web/user")
public class UserController extends ApiResult {
    /**
     * 服务对象
     */
    @Resource
    private UserService userService;

    /**
     * 新增用户
     *
     * @param user 用户
     */
    @PostMapping("/userCreate")
    public CommonResult<String> userCreate(@RequestBody User user) {
        try {
            userService.userCreate(user);
        } catch (Exception e) {
            e.printStackTrace();
            return failure(e.getMessage());
        }
        return success();
    }
}

