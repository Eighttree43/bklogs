package com.eighttree.bklogs.role.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 资源表(Resource)表实体类
 *
 * @author Eighttree
 * @since 2022-08-15 11:10:42
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("resource")
public class Resource extends Model<Resource> {
    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
     * 资源名
     */
    private String resourceName;
    /**
     * 权限路径
     */
    private String url;
    /**
     * 请求方式
     */
    private String requestMethod;
    /**
     * 父权限id
     */
    private Integer parentId;
    /**
     * 是否匿名访问 0否 1是
     */
    private Integer isAnonymous;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 修改时间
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
}

