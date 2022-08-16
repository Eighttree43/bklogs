package com.eighttree.bklogs.role.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.role.dao.RoleDao;
import com.eighttree.bklogs.role.entity.Role;
import com.eighttree.bklogs.role.service.RoleService;
import org.springframework.stereotype.Service;

/**
 * 角色表(Role)表服务实现类
 *
 * @author Eighttree
 * @since 2022-08-15 11:05:39
 */
@Service("roleService")
public class RoleServiceImpl extends ServiceImpl<RoleDao, Role> implements RoleService {

}

