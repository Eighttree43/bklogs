package com.eighttree.bklogs.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 角色-资源关联表
 *
 * @author Eighttree
 * @since 2023-4-11 11:40:37
 */
@TableName(value = "role_resources")
@Data
public class RoleResources implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 角色id
     */
    private Long roleId;

    /**
     * 资源id
     */
    private Long resourcesId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
