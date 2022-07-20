package com.eighttree.bklogs.user.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.user.dao.UserDao;
import com.eighttree.bklogs.user.entity.User;
import com.eighttree.bklogs.user.service.UserService;
import org.springframework.stereotype.Service;

/**
 * (User)表服务实现类
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:54
 */
@Service("userService")
public class UserServiceImpl extends ServiceImpl<UserDao, User> implements UserService {

    /**
     * 新增用户
     *
     * @param user 用户
     */
    @Override
    public void userCreate(User user) {
        user.setId(IdUtil.simpleUUID());
        this.baseMapper.insert(user);
    }
}

