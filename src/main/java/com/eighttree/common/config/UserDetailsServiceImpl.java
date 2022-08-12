package com.eighttree.common.config;

import cn.hutool.core.bean.BeanUtil;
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

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserAuth userAuth = this.userAuthService.getByUsername(username);
        UserDetailDTO userDetailDTO = new UserDetailDTO();
        BeanUtil.copyProperties(userAuth, userDetailDTO);
        return userDetailDTO;
    }
}
