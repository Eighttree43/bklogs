package com.eighttree.bklogs.auth.controller;


import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.UserAuthService;
import com.eighttree.bklogs.auth.util.UserAuthUtil;
import com.eighttree.bklogs.captcha.entity.Captcha;
import com.eighttree.bklogs.captcha.service.CaptchaService;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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
@Api(tags = "登录控制")
@RequestMapping("/openApi")
public class LoginController {
    /**
     * 服务对象
     */
    @Resource
    private UserAuthService userAuthService;
    @Resource
    private CaptchaService captchaService;

    @ApiOperation("登录")
    @GetMapping("/login")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "用户名"),
            @ApiImplicitParam(name = "password", value = "密码")
    })
    public Result<?> login(String username, String password, HttpServletRequest request) {
        log.debug("====用户 {} 登录====", username);
        Map<String, String> map = new HashMap<>(1);
        map.put("token", userAuthService.login(new UserAuth(username, password)));
        return Result.ok(map);
    }

    @ApiOperation("获取登录用户信息")
    @GetMapping("/getUserAuth")
    public Result<?> getUserAuth() {
        return Result.ok(userAuthService.getUserAuth());
    }

    @ApiOperation("注册")
    @GetMapping("/register")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "用户名"),
            @ApiImplicitParam(name = "password", value = "密码")
    })
    public Result<?> register(String username, String password) {
        log.debug("====用户 {} 注册====", username);
        userAuthService.register(new UserAuth(username, password));
        return Result.ok();
    }

    @ApiOperation("登出")
    @GetMapping("/logout")
    public Result<?> logout() {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        log.debug("====用户 {} 登出====", userAuth.getUsername());
        this.userAuthService.logout(userAuth);
        return Result.ok();
    }

    @ApiOperation("生成验证码")
    @GetMapping("/captcha")
    public void captcha(HttpServletResponse response) throws Exception {
        Captcha captcha = captchaService.generateCaptcha();
        //设置cookie
        Cookie cookie = new Cookie(CommonConst.CAPTCHA_ID, captcha.getUuid());
        response.addCookie(cookie);
        //传输图片
        ServletOutputStream out = response.getOutputStream();
        ImageIO.write(captcha.getImage(), "jpg", out);
        out.flush();
    }
}

