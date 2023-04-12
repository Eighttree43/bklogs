package com.eighttree.bklogs.auth.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * 资源表
 *
 * @author Eighttree
 * @since 2023-4-11 11:40:37
 */
@TableName(value = "resources")
@Data
public class Resources implements Serializable {
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 接口路径
     */
    private String apiPath;

    /**
     * 接口名
     */
    private String apiName;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
