package com.eighttree.bklogs.captcha.controller;

import com.eighttree.bklogs.captcha.entity.Captcha;
import com.eighttree.bklogs.captcha.service.CaptchaService;
import com.eighttree.bklogs.common.constant.CommonConst;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

/**
 * @author Eighttree
 */
@RestController
@RequestMapping("/login")
public class CaptchaController {
    @Resource
    CaptchaService captchaService;

    @GetMapping("/captcha")
    public void captcha(String uuid, HttpServletResponse response) throws Exception {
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
