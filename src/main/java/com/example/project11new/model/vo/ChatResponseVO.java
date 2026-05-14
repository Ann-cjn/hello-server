package com.example.project11new.model.vo;

public class ChatResponseVO {
    private String sessionId;
    private String userMessage;
    private String aiResponse;

    public ChatResponseVO(String sessionId, String userMessage, String aiResponse) {
        this.sessionId = sessionId;
        this.userMessage = userMessage;
        this.aiResponse = aiResponse;
    }

    public String getSessionId() { return sessionId; }
    public String getUserMessage() { return userMessage; }
    public String getAiResponse() { return aiResponse; }
}