package com.eighttree.bklogs.auth.service;

import com.eighttree.bklogs.auth.entity.Role;

import java.util.List;

/**
 * UserAuthentication 类
 *
 * @author Eighttree
 * @since 2023/3/14 17:31
 */
public interface UserAuthenticationService {
    /**
     * 获取用户角色
     *
     * @param userId 用户id
     * @return 用户角色列表
     */
    List<Role> userRole(Long userId);

    /**
     * 获取可访问此资源的角色
     *
     * @param resource 资源
     * @return 角色列表
     */
    List<Role> resourceRole(String resource);

    /**
     * 验证用户是否拥有权限
     *
     * @return true-有权
     */
    void hasAuthentication();
}
