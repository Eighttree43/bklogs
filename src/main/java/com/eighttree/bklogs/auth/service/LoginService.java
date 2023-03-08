package com.eighttree.bklogs.auth.service;

import com.eighttree.bklogs.auth.entity.UserAuth;

/**
 * 用户登录服务 类
 *
 * @author Eighttree
 * @since 2023/2/20 13:52
 */
public interface LoginService {
    /**
     * 登录
     *
     * @param userAuth 用户
     * @return token
     */
    String login(UserAuth userAuth);

    /**
     * 登出
     *
     * @param userId 用户id
     */
    void logout(Long userId);

    /**
     * 检测是否登录
     *
     * @return boolean
     */
    boolean isLogin();


}
