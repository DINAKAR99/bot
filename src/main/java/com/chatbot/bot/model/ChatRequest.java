package com.chatbot.bot.model;

import java.util.List;

public class ChatRequest {
    private List<String> messages;

    public ChatRequest(List<String> messages) {
        this.messages = messages;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }
}
