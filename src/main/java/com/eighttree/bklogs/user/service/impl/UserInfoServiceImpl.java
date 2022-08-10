package com.eighttree.bklogs.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.user.dao.UserInfoDao;
import com.eighttree.bklogs.user.dto.UserSelectCommand;
import com.eighttree.bklogs.user.entity.UserInfo;
import com.eighttree.bklogs.user.service.UserInfoService;
import com.eighttree.common.util.Asserts;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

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

        //检查邮箱是否被注册
        UserSelectCommand command = new UserSelectCommand();
        command.setEmail(userInfo.getEmail());
        Asserts.validate(this.getUserCont(command) > 0, "邮箱已被注册");
        //检查用户名是否重复
        command = new UserSelectCommand();
        command.setUsername(userInfo.getUsername());
        Asserts.validate(this.getUserCont(command) > 0, "用户名已被使用");
        //填充默认昵称
        if (ObjectUtils.isEmpty(userInfo.getNickname())) {
            userInfo.setNickname(userInfo.getUsername());
        }
        //创建
        this.userInfoDao.insert(userInfo);
    }

    /**
     * 分页获取用户信息
     *
     * @param command 查询命令
     * @return page
     */
    @Override
    public IPage<HashMap<String, Object>> getPage(UserSelectCommand command) {
        return this.userInfoDao.getPage(command.getPage(), command);
    }

    /**
     * 查询用户数目
     *
     * @param command 命令
     * @return 用户数目
     */
    @Override
    public Long getUserCont(UserSelectCommand command) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        //邮箱
        wrapper.eq(!ObjectUtils.isEmpty(command.getEmail()), UserInfo::getEmail, command.getEmail());
        //用户名
        wrapper.eq(!ObjectUtils.isEmpty(command.getUsername()), UserInfo::getUsername, command.getUsername());
        return this.userInfoDao.selectCount(wrapper);
    }

}

