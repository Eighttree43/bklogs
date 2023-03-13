package com.eighttree.bklogs.openAi.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.openAi.dao.OpenAiContentDao;
import com.eighttree.bklogs.openAi.entity.OpenAiContent;
import com.eighttree.bklogs.openAi.service.OpenAiContentService;
import com.theokanning.openai.completion.chat.ChatMessage;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * (OpenAiContent)表服务实现类
 *
 * @author Eighttree
 * @since 2023-03-13 11:38:18
 */
@Service("openAiContentService")
public class OpenAiContentServiceImpl extends ServiceImpl<OpenAiContentDao, OpenAiContent> implements OpenAiContentService {

    @Resource
    OpenAiContentDao openAiContentDao;
    @Override
    public OpenAiContent createOne(UserAuth userAuth, ChatMessage message, String messageId) {
        OpenAiContent chatContent = OpenAiContent.builder()
                .messageId(messageId)
                .content(message.getContent())
                .role(message.getRole())
                .createUser(userAuth.getId())
                .createTime(new Date())
                .build();
        this.openAiContentDao.insert(chatContent);
        return chatContent;
    }

    @Override
    public void createBatch(UserAuth userAuth, List<ChatMessage> messages, String messageId) {
        List<OpenAiContent> chatContents = new ArrayList<>();
        for (ChatMessage message : messages) {
            OpenAiContent chatContent = OpenAiContent.builder()
                    .messageId(messageId)
                    .content(message.getContent())
                    .role(message.getRole())
                    .createUser(userAuth.getId())
                    .createTime(new Date())
                    .build();
            chatContents.add(chatContent);
        }
        this.openAiContentDao.insertBatch(chatContents);
    }

    @Override
    public List<OpenAiContent> getChatContent(UserAuth userAuth, String messageId) {
        LambdaQueryWrapper<OpenAiContent> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(OpenAiContent::getCreateUser, userAuth.getId());
        if (messageId != null) {
            wrapper.eq(OpenAiContent::getMessageId, messageId);
        }
        return this.openAiContentDao.selectList(wrapper);
    }
}

