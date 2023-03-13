package com.eighttree.bklogs.openAi.util;

import com.eighttree.bklogs.auth.entity.UserAuth;
import com.eighttree.bklogs.common.constant.CommonConst;
import com.theokanning.openai.completion.chat.ChatCompletionChoice;
import com.theokanning.openai.completion.chat.ChatCompletionRequest;
import com.theokanning.openai.completion.chat.ChatCompletionResult;
import com.theokanning.openai.completion.chat.ChatMessage;
import com.theokanning.openai.service.OpenAiService;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * ChatGPTUtil 类
 *
 * @author Eighttree
 * @since 2023/3/13 11:08
 */
public class ChatGPTUtil {
    private final static OpenAiService openAiService = new OpenAiService(CommonConst.OPENAI_API_KEY, Duration.ZERO);

    public static ChatCompletionRequest createChatCompletionRequest(UserAuth userAuth, List<ChatMessage> messages) {
        return ChatCompletionRequest.builder()
                .model("gpt-3.5-turbo")
                .temperature(0.4)
                .presencePenalty(0.0)
                .frequencyPenalty(0.0)
                .n(1)
                .user(userAuth.getUsername())
                .messages(messages).build();
    }

    public static List<ChatMessage> sentChat(ChatCompletionRequest request) {
        ChatCompletionResult result = openAiService.createChatCompletion(request);
        List<ChatCompletionChoice> list = result.getChoices();
        List<ChatMessage> messages = new ArrayList<>(list.size());
        for (ChatCompletionChoice choice : list) {
            ChatMessage message = choice.getMessage();
            messages.add(message);
        }
        return messages;
    }
}
