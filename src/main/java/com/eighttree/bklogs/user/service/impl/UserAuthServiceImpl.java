package com.eighttree.bklogs.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.common.util.Asserts;
import com.eighttree.bklogs.user.dao.UserAuthDao;
import com.eighttree.bklogs.user.entity.UserAuth;
import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.Date;

/**
 * (user_auth)表服务实现类
 *
 * @author Eighttree
 * @since 2022-08-12 10:47:05
 */
@Service("userAuthService")
public class UserAuthServiceImpl extends ServiceImpl<UserAuthDao, UserAuth> implements UserAuthService {
    @Resource
    UserAuthDao userAuthDao;

    /**
     * 登录验证
     *
     * @param userAuth 账户信息
     * @return 账户
     */
    @Override
    public UserAuth login(UserAuth userAuth) {
        LambdaQueryWrapper<UserAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(!ObjectUtils.isEmpty(userAuth.getUsername()), UserAuth::getUsername, userAuth.getUsername());
        UserAuth auth = this.userAuthDao.selectOne(wrapper);
        Asserts.validate(auth == null, "账户不存在");
        Asserts.validate(!userAuth.getPassword().equals(auth.getPassword()), "密码错误");
        //注入登录记录
        auth.setLastLoginTime(new Date());
        this.userAuthDao.insert(auth);
        return auth;
    }

    /**
     * 账户查找
     *
     * @param username 账户名
     * @return 账户信息
     */
    @Override
    public UserAuth getByUsername(String username) {
        LambdaQueryWrapper<UserAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(!ObjectUtils.isEmpty(username), UserAuth::getUsername, username);
        UserAuth userAuth = this.userAuthDao.selectOne(wrapper);
        Asserts.validate(userAuth == null, "账户不存在");
        return userAuth;
    }
}

