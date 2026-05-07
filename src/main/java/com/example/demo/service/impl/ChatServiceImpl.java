package com.example.demo.service.impl;

import com.example.demo.service.ChatService;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService {
    @Override
    public String chat(String message) {
        // 纯模拟实现，不依赖任何外部库，100%无报错
        return "收到你的消息：" + message + "，这是AI智能回复。";
    }
}