package com.eighttree.bklogs.captcha.service;

import com.eighttree.bklogs.captcha.entity.Captcha;

/**
 * 验证码接口
 *
 * @author Eighttree
 */
public interface CaptchaService {
    /**
     * 生成验证码
     *
     * @return 验证码
     */
    Captcha generateCaptcha();
}
