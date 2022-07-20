package com.eighttree.bklogs.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.user.entity.User;

/**
 * (User)表服务接口
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:54
 */
public interface UserService extends IService<User> {
    /**
     * 新增用户
     *
     * @param user 用户
     */
    void userCreate(User user);
}

