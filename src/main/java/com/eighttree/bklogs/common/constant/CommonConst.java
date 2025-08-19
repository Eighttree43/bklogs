package com.eighttree.bklogs.common.constant;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 公共常量
 *
 * @author Eighttree
 */
@Component
@ConfigurationProperties(prefix = "const")
public class CommonConst {
    /**
     * 验证码id key
     */
    public static String CAPTCHA_ID;
    /**
     * 用户信息key前缀
     */
    public static String USER_AUTH_INFO;
    /**
     * token过期时间
     */
    public static long TOKEN_TIME_OUT;
    /**
     * chatGPT 私钥
     */
    public static String OPENAI_API_KEY;

    public static String BAIDU_OCR_AK;

    public static String BAIDU_OCR_SK;

    public static String BAIDU_FANYI_APPID;

    public static String BAIDU_FANYI_SECRETKEY;

    public void setCaptchaId(String captchaId) {
        CAPTCHA_ID = captchaId;
    }

    public void setUserAuthInfo(String userAuthInfo) {
        USER_AUTH_INFO = userAuthInfo;
    }

    public void setTokenTimeOut(String tokenTimeOut) {
        TOKEN_TIME_OUT = Long.parseLong(tokenTimeOut);
    }

    public void setOpenaiApiKey(String openaiApiKey) {
        OPENAI_API_KEY = openaiApiKey;
    }

    public void setBaiduOcrAk(String baiduOcrAk) {
        BAIDU_OCR_AK = baiduOcrAk;
    }

    public void setBaiduOcrSk(String baiduOcrSk) {
        BAIDU_OCR_SK = baiduOcrSk;
    }

    public void setBaiduFanyiAppid(String baiduFanyiAppid) {
        BAIDU_FANYI_APPID = baiduFanyiAppid;
    }

    public void setBaiduFanyiSecretkey(String baiduFanyiSecretkey) {
        BAIDU_FANYI_SECRETKEY = baiduFanyiSecretkey;
    }
}
