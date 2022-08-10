package com.eighttree.bklogs.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.user.dto.UserSelectCommand;
import com.eighttree.bklogs.user.entity.UserInfo;

import java.util.HashMap;

/**
 * (user_info)表服务接口
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:54
 */
public interface UserInfoService extends IService<UserInfo> {
    /**
     * 新增用户
     *
     * @param userInfo 用户
     */
    void userCreate(UserInfo userInfo);

    /**
     * 分页获取用户信息
     *
     * @param command 查询命令
     * @return page
     */
    IPage<HashMap<String, Object>> getPage(UserSelectCommand command);

    /**
     * 查询用户数目
     *
     * @param command 命令
     * @return 用户数目
     */
    Long getUserCont(UserSelectCommand command);
}

