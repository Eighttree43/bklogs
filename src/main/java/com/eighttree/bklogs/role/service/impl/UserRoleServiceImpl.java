package com.eighttree.bklogs.role.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.role.dao.UserRoleDao;
import com.eighttree.bklogs.role.entity.UserRole;
import com.eighttree.bklogs.role.service.UserRoleService;
import org.springframework.stereotype.Service;

/**
 * 用户-角色关联表(UserRole)表服务实现类
 *
 * @author Eighttree
 * @since 2022-08-15 11:19:47
 */
@Service("userRoleService")
public class UserRoleServiceImpl extends ServiceImpl<UserRoleDao, UserRole> implements UserRoleService {

}

