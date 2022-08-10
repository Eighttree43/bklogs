package com.eighttree.bklogs.user.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.eighttree.bklogs.user.dto.UserSelectCommand;
import com.eighttree.bklogs.user.entity.UserInfo;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;

/**
 * (user_info)表数据库访问层
 *
 * @author 八棵树
 * @since 2022-07-20 16:29:54
 */
public interface UserInfoDao extends BaseMapper<UserInfo> {
    /**
     * 分页获取用户信息
     *
     * @param page    分页构造器
     * @param command 查询命令
     * @return page
     */
    IPage<HashMap<String, Object>> getPage(IPage<HashMap<String, Object>> page, @Param("command") UserSelectCommand command);
}

