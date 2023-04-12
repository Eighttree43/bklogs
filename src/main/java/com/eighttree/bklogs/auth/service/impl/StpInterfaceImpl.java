package com.eighttree.bklogs.auth.service.impl;

import cn.dev33.satoken.stp.StpInterface;
import com.eighttree.bklogs.auth.entity.Role;
import com.eighttree.bklogs.auth.service.UserAuthenticationService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * StpInterfaceImpl 类
 *
 * @author Eighttree
 * @since 2023/4/11 15:39
 */
@Component
public class StpInterfaceImpl implements StpInterface {
    @Resource
    UserAuthenticationService userAuthenticationService;

    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        return null;
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        List<Role> list = this.userAuthenticationService.userRole(Long.valueOf(loginId.toString()));
        List<String> role = new ArrayList<>();
        //为所有用户添加默认角色"none"
        role.add("none");
        role.addAll(list.stream().map(Role::getRoleName).collect(Collectors.toList()));
        return role;
    }
}
