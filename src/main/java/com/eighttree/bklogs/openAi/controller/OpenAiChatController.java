package com.eighttree.bklogs.openAi.controller;

import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.auth.util.UserAuthUtil;
import com.eighttree.bklogs.common.result.Result;
import com.eighttree.bklogs.openAi.service.OpenAiChatService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * (OpenAiChat)表控制层
 *
 * @author Eighttree
 * @since 2023-03-09 14:44:32
 */
@Slf4j
@RestController
@Api(tags = "chatGPT聊天控制")
@RequestMapping("/api/openAiChat")
public class OpenAiChatController {
    @Resource
    OpenAiChatService openAiChatService;

    @ApiOperation("创建聊天室")
    @GetMapping("/createChat")
    public Result<String> createChat(String name) {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        this.openAiChatService.createChat(userAuth, name);
        return Result.ok();
    }

    @ApiOperation("进行聊天室对话")
    @GetMapping("/sentMessageWithChat")
    public Result<?> sentMessageWithChat(@RequestParam("message") String message, @RequestParam("chatId") Long chatId) {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        List<String> answer = this.openAiChatService.sentMessageWithChat(userAuth, message, chatId);
        return Result.ok(answer);
    }

    @ApiOperation("获取聊天室")
    @GetMapping("/getChat")
    public Result<?> getChat() {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        return Result.ok(this.openAiChatService.getChat(userAuth));
    }

    @ApiOperation("进行一次性对话")
    @GetMapping("/sentMessage")
    public Result<?> sentMessage(@RequestParam("message") String message) {
        UserAuth userAuth = UserAuthUtil.getUserAuth();
        List<String> answer = this.openAiChatService.sentMessage(userAuth, message);
        return Result.ok(answer);
    }
}
