package com.eighttree.bklogs.common.handler;

import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.redis.service.RedisService;
import lombok.Setter;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 继承SpringSecurity登录类，添加验证码验证
 *
 * @author Eighttree
 */
public class AdminUsernamePasswordCaptchaAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    @Setter
    private RedisService redisService;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
        String captcha = request.getParameter(CommonConst.CAPTCHA_KEY);
        if (!"123456".equals(captcha)) {
            throw new AuthenticationServiceException("验证码错误");
        }
        return super.attemptAuthentication(request, response);
    }
}
