package com.eighttree.bklogs.openAi.controller;

import com.eighttree.bklogs.openAi.service.OpenAiChatContentService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * (OpenAiChatContent)表控制层
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
@RestController
@RequestMapping("openAiChatContent")
public class OpenAiChatContentController {
    /**
     * 服务对象
     */
    @Resource
    private OpenAiChatContentService openAiChatContentService;
}

