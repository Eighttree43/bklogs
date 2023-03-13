package com.eighttree.bklogs.openAi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.openAi.entity.OpenAiContent;
import com.theokanning.openai.completion.chat.ChatMessage;

import java.util.List;

/**
 * (OpenAiContent)表服务接口
 *
 * @author Eighttree
 * @since 2023-03-13 11:38:18
 */
public interface OpenAiContentService extends IService<OpenAiContent> {
    /**
     * 创建一个聊天记录
     *
     * @param userAuth 用户
     * @param message  聊天信息
     * @param messageId   聊天室id
     * @return OpenAiChatContent
     */
    OpenAiContent createOne(UserAuth userAuth, ChatMessage message, String messageId);

    /**
     * 批量创建聊天记录
     *
     * @param userAuth 用户
     * @param messages 聊天信息
     * @param messageId   聊天室id
     * @return OpenAiChatContent
     */
    void createBatch(UserAuth userAuth, List<ChatMessage> messages, String messageId);

    /**
     * 查询聊天记录
     *
     * @param userAuth 用户
     * @param messageId   聊天室id
     * @return List<OpenAiChatContent>
     */
    List<OpenAiContent> getChatContent(UserAuth userAuth, String messageId);
}

