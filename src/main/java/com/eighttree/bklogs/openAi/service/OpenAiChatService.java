package com.eighttree.bklogs.openAi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.openAi.entity.OpenAiChat;

import java.util.List;

/**
 * (OpenAiChat)表服务接口
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
public interface OpenAiChatService extends IService<OpenAiChat> {
    /**
     * 创建一个聊天室
     *
     * @param userAuth 用户
     * @param name     聊天室名
     */
    void createChat(UserAuth userAuth, String name);


    /**
     * 进行一次对话
     *
     * @param userAuth 用户
     * @param message  对话内容
     * @return 回答内容
     */
    List<String> sentMessage(UserAuth userAuth, String message);
    /**
     * 进行一次聊天室对话
     *
     * @param userAuth 用户
     * @param message  对话内容
     * @param chatId   聊天室id
     * @return 回答内容
     */
    List<String> sentMessageWithChat(UserAuth userAuth, String message, Long chatId);
    /**
     * 获取正在进行的聊天室信息
     *
     * @param userAuth 用户
     * @return OpenAiChat
     */
    OpenAiChat getChat(UserAuth userAuth);
}

