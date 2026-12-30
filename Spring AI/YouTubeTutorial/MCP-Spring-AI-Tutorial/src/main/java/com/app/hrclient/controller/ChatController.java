package com.app.hrclient.controller;

import com.app.hrclient.dto.ChatRequest;
import com.app.hrclient.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request ) {

        String answer =
                chatClient
                        .prompt()
                        .user(request.message())
                        .call()
                        .content();

        return new ChatResponse(answer);

    }
}
