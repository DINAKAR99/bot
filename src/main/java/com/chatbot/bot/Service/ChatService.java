package com.chatbot.bot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chatbot.bot.model.ChatRequest;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;

import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatClient chatClient;

    public String askBot(String userQuery) {
        // Create a custom ChatRequest with the user's message
        ChatRequest request = new ChatRequest(List.of(userQuery));

        // Call the chatClient with the custom request
        ChatResponse response = chatClient.call(request);

        // Return the AI's response
        return response.getResult().getOutput().getContent();
    }
}
