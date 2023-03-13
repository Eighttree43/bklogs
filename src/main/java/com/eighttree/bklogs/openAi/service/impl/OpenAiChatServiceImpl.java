package com.eighttree.bklogs.openAi.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.openAi.dao.OpenAiChatDao;
import com.eighttree.bklogs.openAi.entity.OpenAiChat;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import com.eighttree.bklogs.openAi.eum.ChatGPTRoleEum;
import com.eighttree.bklogs.openAi.service.OpenAiChatContentService;
import com.eighttree.bklogs.openAi.service.OpenAiChatService;
import com.eighttree.bklogs.openAi.service.OpenAiContentService;
import com.eighttree.bklogs.openAi.util.ChatGPTUtil;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * (OpenAiChat)表服务实现类
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
@Transactional
@Service
public class OpenAiChatServiceImpl extends ServiceImpl<OpenAiChatDao, OpenAiChat> implements OpenAiChatService {
    @Resource
    OpenAiChatDao openAiChatDao;
    @Resource
    OpenAiChatContentService openAiChatContentService;
    @Resource
    OpenAiContentService openAiContentService;
    private final static Map<Long, List<ChatMessage>> CHAT_ROOM = new HashMap<>();

    private void init(UserAuth userAuth) {
        OpenAiChat chat = this.getChat(userAuth);
        CustomException.throwBy(chat == null, "请先创建聊天室");
        List<OpenAiChatContent> chatContents = this.openAiChatContentService.getChatContent(userAuth, chat.getId());
        List<ChatMessage> text = new ArrayList<>(chatContents.size());

        for (OpenAiChatContent chatContent : chatContents) {
            ChatMessage chatMessage = new ChatMessage(chatContent.getRole(), chatContent.getContent());
            text.add(chatMessage);
        }
        CHAT_ROOM.put(chat.getId(), text);
    }

    @Override
    public void createChat(UserAuth userAuth, String name) {
        OpenAiChat openAiChat = new OpenAiChat();
        openAiChat.setName(name);
        openAiChat.setState(1);
        openAiChat.setCreateTime(new Date());
        openAiChat.setCreateUser(userAuth.getId());
        openAiChat.setUpdateTime(new Date());
        openAiChat.setUpdateUser(userAuth.getId());
        //创建前的检查
        createChatCheck(userAuth, openAiChat);
        this.openAiChatDao.insert(openAiChat);
    }

    private void createChatCheck(UserAuth userAuth, OpenAiChat openAiChat) {
        CustomException.throwBy(openAiChat.getCreateUser() != 1, "没有权限");
        CustomException.throwBy(ObjectUtil.isNotEmpty(getChat(userAuth)), "已存在激活的聊天室");
    }

    @Override
    public List<String> sentMessageWithChat(UserAuth userAuth, String message, Long chatId) {
        if (!CHAT_ROOM.containsKey(chatId)) {
            //初始化聊天记录
            init(userAuth);
        }
        //获取聊天记录
        List<ChatMessage> text = CHAT_ROOM.get(chatId);
        ChatMessage chatMessage = new ChatMessage(ChatGPTRoleEum.USER.getRole(), message);
        //将用户对话插入聊天上下文中
        text.add(chatMessage);
        //获取回答
        ChatCompletionRequest request = ChatGPTUtil.createChatCompletionRequest(userAuth, text);
        List<ChatMessage> messages = ChatGPTUtil.sentChat(request);
        //缓存聊天记录
        text.addAll(messages);
        CHAT_ROOM.put(chatId, text);
        //存储聊天记录
        this.openAiChatContentService.createOne(userAuth, chatMessage, chatId);
        this.openAiChatContentService.createBatch(userAuth, messages, chatId);
        return getResultChat(messages);
    }

    @Override
    public List<String> sentMessage(UserAuth userAuth, String message) {
        List<ChatMessage> text = new ArrayList<>();
        ChatMessage chatMessage = new ChatMessage(ChatGPTRoleEum.USER.getRole(), message);
        text.add(chatMessage);
        ChatCompletionRequest request = ChatGPTUtil.createChatCompletionRequest(userAuth, text);
        List<ChatMessage> messages = ChatGPTUtil.sentChat(request);
        text.addAll(messages);
        String uuid = IdUtil.simpleUUID();
        this.openAiContentService.createBatch(userAuth, text, uuid);
        return getResultChat(messages);
    }

    @Override
    public OpenAiChat getChat(UserAuth userAuth) {
        LambdaQueryWrapper<OpenAiChat> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OpenAiChat::getCreateUser, userAuth.getId());
        wrapper.eq(OpenAiChat::getState, 1);
        return this.openAiChatDao.selectOne(wrapper);
    }


    private List<String> getResultChat(List<ChatMessage> messages) {
        List<String> resultChat = new ArrayList<>(messages.size());
        for (ChatMessage message : messages) {
            resultChat.add(message.getContent());
        }
        return resultChat;
    }
}
