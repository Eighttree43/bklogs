package com.eighttree.bklogs.auth.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.dao.UserAuthDao;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.LoginService;
import com.eighttree.bklogs.auth.service.UserAuthService;
import com.eighttree.bklogs.auth.util.UserAuthUtil;
import com.eighttree.bklogs.common.exception.CustomException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * (UserAuth)表服务实现类
 *
 * @author zzh
 * @since 2023-02-10 17:08:09
 */
@Service
@Slf4j
public class UserAuthServiceImpl extends ServiceImpl<UserAuthDao, UserAuth> implements UserAuthService {

    @Resource
    UserAuthDao userAuthDao;
    @Resource
    LoginService loginService;

    @Override
    public String login(UserAuth userAuth) {
        String username = userAuth.getUsername();
        CustomException.throwBy(StrUtil.isEmpty(username), "用户名不能为空");
        String password = userAuth.getPassword();
        CustomException.throwBy(StrUtil.isEmpty(password), "密码不能为空");


        LambdaQueryWrapper<UserAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserAuth::getUsername, username);
        //从数据库中查找用户
        userAuth = this.userAuthDao.selectOne(wrapper);
        CustomException.throwBy(ObjectUtil.isNull(userAuth), "用户不存在");
        password = SecureUtil.sha256(password);
        CustomException.throwBy(!ObjectUtil.equal(password, userAuth.getPassword()), "用户密码错误");

        return this.loginService.login(userAuth);
    }

    @Override
    public void register(UserAuth userAuth) {
        CustomException.throwBy(StrUtil.isEmpty(userAuth.getUsername()), "用户名不能为空");
        CustomException.throwBy(StrUtil.isEmpty(userAuth.getPassword()), "密码不能为空");

        LambdaQueryWrapper<UserAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserAuth::getUsername, userAuth.getUsername());
        CustomException.throwBy(this.userAuthDao.selectCount(wrapper) > 0, "用户名重复");

        userAuth.setPassword(SecureUtil.sha256(userAuth.getPassword()));
        Date date = new Date();
        userAuth.setCreateTime(date);
        userAuth.setUpdateTime(date);

        this.userAuthDao.insert(userAuth);
    }

    @Override
    public void logout(UserAuth userAuth) {
        Long userId = userAuth.getId();
        this.loginService.logout(userId);
    }

    @Override
    public UserAuth getUserAuth() {
        return UserAuthUtil.getUserAuth();
    }
}

