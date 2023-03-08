package com.eighttree.bklogs.auth.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModel;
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
@ApiModel(value = "UserAuth", description = "用户信息")
public class UserAuth extends Model<UserAuth> {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 账户
     */
    private String username;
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
