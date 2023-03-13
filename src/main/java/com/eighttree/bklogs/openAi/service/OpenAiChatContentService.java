package com.eighttree.bklogs.openAi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import com.theokanning.openai.completion.chat.ChatMessage;

import java.util.List;

/**
 * (OpenAiChatContent)表服务接口
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:33
 */
public interface OpenAiChatContentService extends IService<OpenAiChatContent> {
    /**
     * 创建一个聊天记录
     *
     * @param userAuth 用户
     * @param message  聊天信息
     * @param chatId   聊天室id
     * @return OpenAiChatContent
     */
    OpenAiChatContent createOne(UserAuth userAuth, ChatMessage message, Long chatId);

    /**
     * 批量创建聊天记录
     *
     * @param userAuth 用户
     * @param messages 聊天信息
     * @param chatId   聊天室id
     * @return OpenAiChatContent
     */
    void createBatch(UserAuth userAuth, List<ChatMessage> messages, Long chatId);

    /**
     * 删除聊天记录
     *
     * @param chatId 聊天室id
     */
    void deleteByChatId(Long chatId);

    /**
     * 查询聊天记录
     *
     * @param userAuth 用户
     * @param chatId   聊天室id
     * @return List<OpenAiChatContent>
     */
    List<OpenAiChatContent> getChatContent(UserAuth userAuth, Long chatId);
}

