package com.eighttree.bklogs.openAi.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * (OpenAiChat)表实体类
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class OpenAiChat extends Model<OpenAiChat> {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 聊天室名
     */
    private String name;
    /**
     * 聊天室状态 0-关闭 1-正常
     */
    private Integer state;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 创建人id
     */
    private Long createUser;
    /**
     * 更新时间
     */
    private Date updateTime;
    /**
     * 更新人
     */
    private Long updateUser;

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

