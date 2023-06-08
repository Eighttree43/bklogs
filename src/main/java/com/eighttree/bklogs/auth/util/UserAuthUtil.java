package com.eighttree.bklogs.auth.util;

import cn.dev33.satoken.stp.StpUtil;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

/**
 * UserAuthUtil 类
 *
 * @author Eighttree
 * @since 2023/2/24 16:31
 */
@Component
public class UserAuthUtil {

    @Resource
    private RedisService<UserAuth> redisService;

    private static UserAuthUtil util;

    @PostConstruct
    public void init() {
        util = this;
        util.redisService = this.redisService;
    }

    /**
     * 获取当前用户信息
     *
     * @return UserAuth
     */
    public static UserAuth getUserAuth() {
        CustomException.throwBy(!StpUtil.isLogin(), "用户未登录");
        long userId = StpUtil.getLoginIdAsLong();
        return util.redisService.get(CommonConst.USER_AUTH_INFO + userId);
    }

    public static Long getUserId() {
        return getUserAuth().getId();
    }
}
