package com.eighttree.bklogs.openAi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.eighttree.bklogs.common.exception.CustomException;
import com.eighttree.bklogs.openAi.dao.OpenAiChatContentDao;
import com.eighttree.bklogs.openAi.dao.OpenAiChatDao;
import com.eighttree.bklogs.openAi.entity.OpenAiChat;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import com.eighttree.bklogs.openAi.service.OpenAiChatService;
import com.theokanning.openai.completion.chat.ChatCompletionChoice;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatCompletionResult;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.service.OpenAiService;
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
    OpenAiChatContentDao openAiChatContentDao;
    private final static String SYSTEM = "system";
    private final static String USER = "user";
    private final static String ASSISTANT = "assistant";
    private final OpenAiService openAiService = new OpenAiService(CommonConst.OPENAI_API_KEY);

    private final static Map<String, List<ChatMessage>> CHAT_ROOM = new HashMap<>();

    private void init(UserAuth userAuth) {
        List<OpenAiChat> chats = this.getChat(userAuth);
        CustomException.throwBy(chats == null, "请先创建聊天室");

        LambdaQueryWrapper<OpenAiChatContent> wrapper2 = new LambdaQueryWrapper<>();
        wrapper2.eq(OpenAiChatContent::getChatId, chats.get(0).getId());
        List<OpenAiChatContent> chatContents = this.openAiChatContentDao.selectList(wrapper2);
        List<ChatMessage> text = new ArrayList<>(chatContents.size());

        for (OpenAiChatContent chatContent : chatContents) {
            ChatMessage chatMessage = new ChatMessage(chatContent.getRole(), chatContent.getContent());
            text.add(chatMessage);
        }
        CHAT_ROOM.put(userAuth.getUsername(), text);
    }

    @Override
    public List<String> createChat(UserAuth userAuth, String system) {
        List<ChatMessage> text = new ArrayList<>();
        ChatMessage message = new ChatMessage(SYSTEM, system);
        text.add(message);
        CHAT_ROOM.put(userAuth.getUsername(), text);
        ChatCompletionRequest request = createChatCompletionRequest(userAuth, text);

        OpenAiChat openAiChat = new OpenAiChat();
        openAiChat.setName(userAuth.getUsername() + "的聊天室");
        openAiChat.setState(1);
        openAiChat.setCreateTime(new Date());
        openAiChat.setCreateUser(userAuth.getId());
        openAiChat.setUpdateTime(new Date());
        openAiChat.setUpdateUser(userAuth.getId());

        this.openAiChatDao.insert(openAiChat);
        OpenAiChatContent chatContent = new OpenAiChatContent();
        chatContent.setChatId(openAiChat.getId());
        chatContent.setContent(message.getContent());
        chatContent.setRole(message.getRole());
        chatContent.setCreateUser(userAuth.getId());
        chatContent.setCreateTime(new Date());
        this.openAiChatContentDao.insert(chatContent);

        return sentChat(userAuth, request, openAiChat.getId());
    }

    @Override
    public List<String> sentMessage(UserAuth userAuth, String message, Long chatId) {
        if (!CHAT_ROOM.containsKey(userAuth.getUsername())) {
            init(userAuth);
        }
        List<ChatMessage> text = CHAT_ROOM.get(userAuth.getUsername());
        ChatMessage chatMessage = new ChatMessage(USER, message);
        text.add(chatMessage);
        CHAT_ROOM.put(userAuth.getUsername(), text);
        OpenAiChatContent chatContent = new OpenAiChatContent();
        chatContent.setChatId(chatId);
        chatContent.setContent(message);
        chatContent.setRole(USER);
        chatContent.setCreateUser(userAuth.getId());
        chatContent.setCreateTime(new Date());
        this.openAiChatContentDao.insert(chatContent);

        ChatCompletionRequest request = createChatCompletionRequest(userAuth, text);
        return sentChat(userAuth, request, chatId);
    }

    @Override
    public List<OpenAiChat> getChat(UserAuth userAuth) {
        LambdaQueryWrapper<OpenAiChat> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OpenAiChat::getCreateUser, userAuth.getId());
        wrapper.eq(OpenAiChat::getState, 1);
        return this.openAiChatDao.selectList(wrapper);
    }

    private List<String> sentChat(UserAuth userAuth, ChatCompletionRequest request, Long chatId) {
        ChatCompletionResult result = openAiService.createChatCompletion(request);
        List<ChatCompletionChoice> list = result.getChoices();
        List<String> resultChat = new ArrayList<>(list.size());
        List<OpenAiChatContent> chatContents = new ArrayList<>(list.size());
        for (ChatCompletionChoice choice : list) {
            ChatMessage message = choice.getMessage();
            List<ChatMessage> text = CHAT_ROOM.get(userAuth.getUsername());
            text.add(message);
            resultChat.add(message.getContent());

            OpenAiChatContent chatContent = new OpenAiChatContent();
            chatContent.setChatId(chatId);
            chatContent.setContent(message.getContent());
            chatContent.setRole(message.getRole());
            chatContent.setCreateUser(userAuth.getId());
            chatContent.setCreateTime(new Date());
            chatContents.add(chatContent);
        }
        this.openAiChatContentDao.insertBatch(chatContents);
        return resultChat;
    }

    private ChatCompletionRequest createChatCompletionRequest(UserAuth userAuth, List<ChatMessage> messages) {
        return ChatCompletionRequest.builder()
                .model("gpt-3.5-turbo")
                .temperature(0.4)
                .presencePenalty(0.0)
                .frequencyPenalty(0.0)
                .n(1)
                .user(userAuth.getUsername())
                .messages(messages).build();
    }
}
