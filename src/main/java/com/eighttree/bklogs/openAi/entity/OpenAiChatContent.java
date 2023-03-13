package com.eighttree.bklogs.openAi.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * (OpenAiChatContent)表实体类
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Builder
public class OpenAiChatContent extends Model<OpenAiChatContent> {
    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 聊天室id
     */
    private Long chatId;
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

