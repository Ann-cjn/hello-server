package com.example.project11new.service;

import com.example.project11new.model.dto.ChatRequestDTO;
import com.example.project11new.model.vo.ChatResponseVO;

public interface ChatService {
    ChatResponseVO chat(ChatRequestDTO dto);
}