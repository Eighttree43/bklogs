package com.eighttree.bklogs.auth.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.dao.UserAuthDao;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.service.UserAuthService;
import com.eighttree.bklogs.common.utils.Asserts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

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

    @Override
    public void login(UserAuth userAuth) {
        String username = userAuth.getUsername();
        Asserts.errorMessage(StrUtil.isEmpty(username), "用户名不能为空");
        String password = userAuth.getPassword();
        Asserts.errorMessage(StrUtil.isEmpty(password), "密码不能为空");


        LambdaQueryWrapper<UserAuth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserAuth::getUsername, username);
        //从数据库中查找用户
        userAuth = this.userAuthDao.selectOne(wrapper);
        Asserts.errorMessage(ObjectUtil.isNull(userAuth), "用户不存在");
        userAuth.setPassword(SecureUtil.sha256(password));
        Asserts.errorMessage(ObjectUtil.equal(password, userAuth.getPassword()), "用户密码错误");
        //用户登录
        StpUtil.login(userAuth.getId());
        log.debug("====用户 {} 登录成功====", username);
    }
}

