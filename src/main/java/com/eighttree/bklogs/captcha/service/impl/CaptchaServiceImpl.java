package com.eighttree.bklogs.captcha.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.core.util.IdUtil;
import com.eighttree.bklogs.captcha.entity.Captcha;
import com.eighttree.bklogs.captcha.service.CaptchaService;
import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author Eighttree
 */
@Service
public class CaptchaServiceImpl implements CaptchaService {
    @Resource
    RedisService<String> redisService;

    @Override
    public Captcha generateCaptcha() {
        Captcha captcha = new Captcha();
        captcha.setUuid(IdUtil.simpleUUID());
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(400, 100);
        captcha.setImage(lineCaptcha.getImage());
        redisService.set(captcha.getUuid(), lineCaptcha.getCode());
        return captcha;
    }
}
