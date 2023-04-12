package com.eighttree.bklogs.auth.service.impl;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.context.model.SaRequest;
import cn.dev33.satoken.stp.StpUtil;
import com.eighttree.bklogs.auth.dao.RoleDao;
import com.eighttree.bklogs.auth.entity.Role;
import com.eighttree.bklogs.auth.service.UserAuthenticationService;
import com.eighttree.bklogs.common.exception.CustomException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * UserAuthenticationImpl 类
 *
 * @author Eighttree
 * @since 2023/3/14 17:31
 */
@Service
public class UserAuthenticationServiceImpl implements UserAuthenticationService {
    @Resource
    RoleDao roleDao;

    @Override
    public List<Role> userRole(Long userId) {
        return this.roleDao.searchAllByUserId(userId);
    }

    @Override
    public List<Role> resourceRole(String resource) {
        return this.roleDao.searchAllByResource(resource);
    }

    @Override
    public void hasAuthentication() {
        SaRequest request = SaHolder.getRequest();
        String path = request.getRequestPath();
        //查询访问资源所需要的角色
        List<Role> list = this.resourceRole(path);
        String[] role;
        if (list == null || list.isEmpty()) {
            //若此资源没有配置角色权限，则默认"none"可访问
            role = new String[]{"none"};
        } else {
            role = list.stream().map(Role::getRoleName).toArray(String[]::new);
        }
        CustomException.throwBy(!StpUtil.hasRoleOr(role), "当前用户没有权限");
    }
}
