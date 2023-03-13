package com.eighttree.bklogs.openAi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.openAi.dao.OpenAiChatContentDao;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import com.eighttree.bklogs.openAi.service.OpenAiChatContentService;
import com.theokanning.openai.completion.chat.ChatMessage;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * (OpenAiChatContent)表服务实现类
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:33
 */
@Service("openAiChatContentService")
public class OpenAiChatContentServiceImpl extends ServiceImpl<OpenAiChatContentDao, OpenAiChatContent> implements OpenAiChatContentService {

    @Resource
    OpenAiChatContentDao openAiChatContentDao;

    @Override
    public OpenAiChatContent createOne(UserAuth userAuth, ChatMessage message, Long chatId) {
        OpenAiChatContent chatContent = OpenAiChatContent.builder()
                .chatId(chatId)
                .content(message.getContent())
                .role(message.getRole())
                .createUser(userAuth.getId())
                .createTime(new Date())
                .build();
        this.openAiChatContentDao.insert(chatContent);
        return chatContent;
    }

    @Override
    public void createBatch(UserAuth userAuth, List<ChatMessage> messages, Long chatId) {
        List<OpenAiChatContent> chatContents = new ArrayList<>();
        for (ChatMessage message : messages) {
            OpenAiChatContent chatContent = OpenAiChatContent.builder()
                    .chatId(chatId)
                    .content(message.getContent())
                    .role(message.getRole())
                    .createUser(userAuth.getId())
                    .createTime(new Date())
                    .build();
            chatContents.add(chatContent);
        }
        this.openAiChatContentDao.insertBatch(chatContents);
    }

    @Override
    public void deleteByChatId(Long chatId) {
        LambdaQueryWrapper<OpenAiChatContent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OpenAiChatContent::getChatId, chatId);
        this.openAiChatContentDao.delete(wrapper);
    }

    @Override
    public List<OpenAiChatContent> getChatContent(UserAuth userAuth, Long chatId) {
        LambdaQueryWrapper<OpenAiChatContent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OpenAiChatContent::getCreateUser, userAuth.getId());
        if (chatId != null) {
            wrapper.eq(OpenAiChatContent::getChatId, chatId);
        }
        return this.openAiChatContentDao.selectList(wrapper);
    }
}

