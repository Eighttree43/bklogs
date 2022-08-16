package com.eighttree.bklogs.role.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.role.dao.RoleResourceDao;
import com.eighttree.bklogs.role.entity.RoleResource;
import com.eighttree.bklogs.role.service.RoleResourceService;
import org.springframework.stereotype.Service;

/**
 * 角色-资源关联表(RoleResource)表服务实现类
 *
 * @author Eighttree
 * @since 2022-08-15 11:19:07
 */
@Service("roleResourceService")
public class RoleResourceServiceImpl extends ServiceImpl<RoleResourceDao, RoleResource> implements RoleResourceService {

}

