package com.eighttree.bklogs.role.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.role.dao.ResourceDao;
import com.eighttree.bklogs.role.entity.Resource;
import com.eighttree.bklogs.role.service.ResourceService;
import org.springframework.stereotype.Service;

/**
 * 资源表(Resource)表服务实现类
 *
 * @author Eighttree
 * @since 2022-08-15 11:10:42
 */
@Service("resourceService")
public class ResourceServiceImpl extends ServiceImpl<ResourceDao, Resource> implements ResourceService {

}

