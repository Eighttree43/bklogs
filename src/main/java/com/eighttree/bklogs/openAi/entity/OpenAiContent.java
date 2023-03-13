package com.eighttree.bklogs.openAi.entity;


import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * (OpenAiContent)表实体类
 *
 * @author Eighttree
 * @since 2023-03-13 11:38:18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
public class OpenAiContent extends Model<OpenAiContent> {
    /**
     * 主键id
     */
    private Long id;
    /**
     * 一次性对话id
     */
    private String messageId;
    /**
     * 角色
     */
    private String role;
    /**
     * 对话
     */
    private String content;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 创建人id
     */
    private Long createUser;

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

