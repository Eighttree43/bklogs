package com.eighttree.bklogs.auth.entity;


import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * (UserAuth)表实体类
 *
 * @author Eighttree
 * @since 2023-02-13 15:40:09
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class UserAuth extends Model<UserAuth> {
    /**
     * 主键id
     */
    private Long id;
    /**
     * 账户
     */
    private String username;
    /**
     * 真实姓名
     */
    private String realName;
    /**
     * 密码
     */
    private String password;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 获取主键值
     *
     * @return 主键值
     */
    @Override
    public Serializable pkVal() {
        return this.id;
    }

    public UserAuth() {

    }

    public UserAuth(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
