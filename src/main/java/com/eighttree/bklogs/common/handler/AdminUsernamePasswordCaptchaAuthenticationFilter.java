package com.eighttree.bklogs.common.handler;

import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.redis.service.RedisService;
import lombok.Setter;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 继承SpringSecurity登录类，添加验证码验证
 *
 * @author Eighttree
 */
public class AdminUsernamePasswordCaptchaAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    @Setter
    private RedisService<String> redisService;

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) {
        //用户输入的验证码值
        String captcha = request.getParameter(CommonConst.CAPTCHA_CODE);
        //验证码id
        String captchaId = getCaptchaId(request);

        if (captchaId == null || !redisService.hasKey(CommonConst.CAPTCHA_CODE + captchaId)) {

            throw new AuthenticationServiceException("验证码过期，请点击刷新");
        }
        //正确的验证码值
        String captchaCode = redisService.get(CommonConst.CAPTCHA_CODE + captchaId);
        if (captchaCode == null || !captchaCode.equals(captcha)) {

            throw new AuthenticationServiceException("验证码错误");
        }

        try {
            return super.attemptAuthentication(request, response);
        } finally {
            //验证码只能验证一次
            redisService.delete(CommonConst.CAPTCHA_CODE + captchaId);
        }
    }

    /**
     * 从cookie中获取captchaId
     *
     * @param request request
     * @return captchaId
     */
    private String getCaptchaId(HttpServletRequest request) {
        String captchaId = null;
        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookies.length == 0) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (CommonConst.CAPTCHA_ID.equals(cookie.getName())) {
                captchaId = cookie.getValue();
            }
        }
        return captchaId;
    }
}
