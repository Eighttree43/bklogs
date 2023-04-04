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

    /**
     * 验证验证码
     *
     * @param code      验证码的值
     * @param captchaId 验证码id
     */
    void captchaVerify(String captchaId, String code);

    /**
     * 删除验证码
     *
     * @param captchaId 验证码id
     */
    void deleteCaptcha(String captchaId);
}
