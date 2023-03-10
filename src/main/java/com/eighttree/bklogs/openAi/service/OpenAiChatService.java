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

    List<String> createChat(UserAuth userAuth, String system);

    List<String> sentMessage(UserAuth userAuth, String message, Long chatId);

    List<OpenAiChat> getChat(UserAuth userAuth);
}

