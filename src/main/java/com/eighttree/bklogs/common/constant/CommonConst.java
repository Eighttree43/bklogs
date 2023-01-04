package com.eighttree.bklogs.common.constant;

/**
 * 公共常量
 *
 * @author Eighttree
 */
public class CommonConst {

    /**
     * JSON 格式
     */
    public static final String APPLICATION_JSON = "application/json;charset=utf-8";
    /**
     * Token密钥
     */
    public static final String JWT_SECRET = "www.eighttree.com";
    /**
     * Token过期时间 毫秒
     */
    public static final long EXPIRE_TIME = 20 * 60 * 60 * 1000;
    /**
     * 用户名
     */
    public static final String USERNAME = "username";
    /**
     * 用户id
     */
    public static final String USER_ID = "user_id";
    /**
     * 用户角色信息
     */
    public static final String USER_AUTHORITIES = "user_authorities";
    /**
     * 验证码值
     */
    public static final String CAPTCHA_CODE = "captcha_code:";
    /**
     * 验证码id
     */
    public static final String CAPTCHA_ID = "captcha_id";
    /**
     * 登录的用户
     */
    public static final String USER_DETAIL = "user_detail:";
    /**
     * 请求失败状态值
     */
    public static final Integer SC_INTERNAL_SERVER_ERROR_500 = 500;
    /**
     * 请求成功状态值
     */
    public static final Integer SC_OK_200 = 200;

    public static final Integer SC_JEECG_NO_AUTHZ = 510;
}
