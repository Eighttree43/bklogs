package com.eighttree.bklogs.user.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.eighttree.bklogs.role.dao.RoleDao;
import com.eighttree.bklogs.user.dto.UserDetailDTO;
import com.eighttree.bklogs.user.entity.UserAuth;
import com.eighttree.bklogs.user.service.UserAuthService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 用户登录处理
 *
 * @author Eighttree
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Resource
    UserAuthService userAuthService;
    @Resource
    RoleDao roleDao;

    /**
     * 组装用户详情
     *
     * @param username 登录用户的账户名
     * @return 用户详情
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAuth userAuth = this.userAuthService.getByUsername(username);
        UserDetailDTO userDetailDTO = new UserDetailDTO();
        BeanUtil.copyProperties(userAuth, userDetailDTO);
        //组装绑定的角色信息
        userDetailDTO.setRoleList(this.roleDao.getRoleLabelListByUserId(userAuth.getId()));
        return userDetailDTO;
    }
}
