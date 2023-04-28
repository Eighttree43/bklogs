package com.eighttree.bklogs.auth.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.auth.entity.UserAuth;

/**
 * (UserAuth)表服务接口
 *
 * @author zzh
 * @since 2023-02-10 17:08:08
 */
public interface UserAuthService extends IService<UserAuth> {
    /**
     * 登录
     *
     * @param userAuth 用户信息
     * @return token
     */
    String login(UserAuth userAuth);

    /**
     * 注册账号
     *
     * @param userAuth 用户信息
     */
    void register(UserAuth userAuth);

    /**
     * 登出
     *
     * @param userAuth 用户信息
     */
    void logout(UserAuth userAuth);

    /**
     * 获取当前登录用户信息
     *
     * @return 用户信息
     */
    UserAuth getUserAuth();
}

