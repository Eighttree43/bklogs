package com.eighttree.bklogs.user.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.common.util.Asserts;
import com.eighttree.bklogs.role.dao.RoleDao;
import com.eighttree.bklogs.user.dao.UserAuthDao;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import com.eighttree.bklogs.user.entity.UserAuth;
import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;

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
    @Resource
    RoleDao roleDao;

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

    /**
     * 获取登录账户信息
     *
     * @param username 账户名
     * @return 账户信息
     */
    @Override
    public UserDetailDTO getUserDetailByUsername(String username) {
        UserAuth userAuth = this.getByUsername(username);
        UserDetailDTO userDetailDTO = new UserDetailDTO();
        BeanUtil.copyProperties(userAuth, userDetailDTO);
        //组装绑定的角色信息
        userDetailDTO.setRoleList(this.roleDao.getRoleLabelListByUserId(userAuth.getId()));
        return userDetailDTO;
    }
}

