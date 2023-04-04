package com.eighttree.bklogs.captcha.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.core.util.IdUtil;
import com.eighttree.bklogs.captcha.entity.Captcha;
import com.eighttree.bklogs.captcha.service.CaptchaService;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.redis.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * @author Eighttree
 */
@Slf4j
@Service
public class CaptchaServiceImpl implements CaptchaService {
    @Resource
    RedisService<String> redisService;

    @Override
    public Captcha generateCaptcha() {
        Captcha captcha = new Captcha();
        //生成验证码id
        captcha.setUuid(IdUtil.simpleUUID());
        //获取验证码
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(400, 100);
        //图片
        captcha.setImage(lineCaptcha.getImage());
        log.debug("验证码生成成功-----> {}", lineCaptcha.getCode());
        //将验证码id作为key，内容作为value存入redis中
        redisService.set(CommonConst.CAPTCHA_ID + captcha.getUuid(), lineCaptcha.getCode(), 1, TimeUnit.MINUTES);
        return captcha;
    }

    @Override
    public void captchaVerify(String captchaId, String code) {
        CustomException.throwBy(!redisService.hasKey(CommonConst.CAPTCHA_ID + captchaId), "验证码已失效");
        CustomException.throwBy(!code.equals(redisService.get(CommonConst.CAPTCHA_ID + captchaId)), "验证码不正确");
    }

    @Override
    public void deleteCaptcha(String captchaId) {
        redisService.delete(CommonConst.CAPTCHA_ID + captchaId);
    }
}
