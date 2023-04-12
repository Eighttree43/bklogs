package com.eighttree.bklogs.auth.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.auth.entity.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Eighttree
 * @since 2023-4-11 11:40:37
 */
public interface RoleDao extends BaseMapper<Role> {
    /**
     * 获取用户角色
     *
     * @param userId 用户id
     * @return 用户角色列表
     */
    List<Role> searchAllByUserId(@Param("userId") Long userId);
    /**
     * 获取可访问此资源的角色
     *
     * @param resource 资源
     * @return 角色列表
     */
    List<Role> searchAllByResource(@Param("resource") String resource);
}




