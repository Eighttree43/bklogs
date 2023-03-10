package com.eighttree.bklogs.openAi.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.eighttree.bklogs.openAi.dao.OpenAiChatContentDao;
import com.eighttree.bklogs.openAi.entity.OpenAiChatContent;
import com.eighttree.bklogs.openAi.service.OpenAiChatContentService;
import org.springframework.stereotype.Service;

/**
 * (OpenAiChatContent)表服务实现类
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:33
 */
@Service("openAiChatContentService")
public class OpenAiChatContentServiceImpl extends ServiceImpl<OpenAiChatContentDao, OpenAiChatContent> implements OpenAiChatContentService {

}

