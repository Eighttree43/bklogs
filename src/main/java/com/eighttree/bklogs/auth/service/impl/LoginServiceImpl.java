package com.eighttree.bklogs.auth.service.impl;

import cn.dev33.satoken.stp.SaLoginModel;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.LoginService;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.redis.service.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

/**
 * LoginServiceImpl 类
 *
 * @author Eighttree
 * @since 2023/2/20 13:59
 */
@Slf4j
@Service
public class LoginServiceImpl implements LoginService {
    @Resource
    RedisService<Object> redisService;

    @Override
    public String login(UserAuth userAuth) {
        SaLoginModel loginModel = SaLoginModel.create();
        loginModel.setIsWriteHeader(false);
        //登录
        StpUtil.login(userAuth.getId(), CommonConst.TOKEN_TIME_OUT);
        //获取token
        SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
        //缓存信息
        cacheUserInfo(userAuth);
        return tokenInfo.tokenValue;
    }

    @Override
    public void logout(Long userId) {
        StpUtil.logout();
        cleanCache(userId);
    }

    @Override
    public boolean isLogin() {
        try {
            StpUtil.checkLogin();
        } catch (Exception e) {
            e.printStackTrace();
            throw new CustomException("用户未登录", false);
        }
        return true;
    }

    /**
     * 缓存用户信息
     *
     * @param userAuth 用户
     */
    private void cacheUserInfo(UserAuth userAuth) {
        log.debug("缓存用户信息::::{}", userAuth.getUsername());
        redisService.set(CommonConst.USER_AUTH_INFO + userAuth.getId(), userAuth, CommonConst.TOKEN_TIME_OUT, TimeUnit.SECONDS);
    }

    /**
     * 清除用户缓存
     *
     * @param userId 用户id
     */
    private void cleanCache(Long userId) {
        log.debug("清除用户缓存::::{}", userId);
        redisService.delete(CommonConst.USER_AUTH_INFO + userId);
    }
}
