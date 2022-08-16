package com.eighttree.bklogs.role.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.eighttree.bklogs.role.dto.ResourceRoleDTO;
import com.eighttree.bklogs.role.entity.Role;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 角色表(Role)表数据库访问层
 *
 * @author Eighttree
 * @since 2022-08-15 11:05:39
 */
@Mapper
public interface RoleDao extends BaseMapper<Role> {
    /**
     * 获取权限-角色对应信息
     *
     * @return ResourceRoleDTO
     */
    List<ResourceRoleDTO> getResourceRoleList();

    /**
     * 获取用户对应角色列表
     *
     * @param userId
     * @return
     */
    List<String> getRoleLabelListByUserId(String userId);
}

