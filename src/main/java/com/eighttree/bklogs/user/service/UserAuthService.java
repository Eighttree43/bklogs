package com.eighttree.bklogs.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import com.eighttree.bklogs.user.entity.UserAuth;

/**
 * (user_auth)表服务接口
 *
 * @author Eighttree
 * @since 2022-08-12 10:47:05
 */
public interface UserAuthService extends IService<UserAuth> {

    /**
     * 账户查找
     *
     * @param username 账户名
     * @return 账户信息
     */
    UserAuth getByUsername(String username);

    /**
     * 获取登录账户信息
     *
     * @param username 账户名
     * @return 账户信息
     */
    UserDetailDTO getUserDetailByUsername(String username);
}

