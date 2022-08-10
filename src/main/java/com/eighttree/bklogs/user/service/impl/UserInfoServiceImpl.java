package com.eighttree.bklogs.user.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.user.dao.UserInfoDao;
import com.eighttree.bklogs.user.entity.UserInfo;
import com.eighttree.bklogs.user.service.UserInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;

/**
 * (user_info)表服务实现类
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:54
 */
@Service
public class UserInfoServiceImpl extends ServiceImpl<UserInfoDao, UserInfo> implements UserInfoService {

    @Resource
    UserInfoDao userInfoDao;

    /**
     * 新增用户
     *
     * @param userInfo 用户
     */
    @Override
    public void userCreate(UserInfo userInfo) {
        this.userInfoDao.insert(userInfo);
    }

    /**
     * 分页获取用户信息
     *
     * @param pageNum  当前页
     * @param pageSize 页面大小
     * @return page
     */
    @Override
    public IPage<HashMap<String, Object>> getPage(Integer pageNum, Integer pageSize) {
        IPage<HashMap<String, Object>> page = new Page<>(pageNum, pageSize);
        return this.userInfoDao.getPage(page);
    }
}

