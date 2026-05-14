package com.example.project11new.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.example.project11new.model.dto.ChatRequestDTO;
import com.example.project11new.model.vo.ChatResponseVO;
import com.example.project11new.service.ChatService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class ChatServiceImpl implements ChatService {

    private final StringRedisTemplate stringRedisTemplate;
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Value("${dashscope.api-key}")
    private String apiKey;

    public ChatServiceImpl(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public ChatResponseVO chat(ChatRequestDTO requestDTO) {
        String sessionId = requestDTO.getSessionId();
        String message = requestDTO.getMessage();

        JSONObject body = new JSONObject();
        body.put("model", "qwen-turbo");

        JSONObject input = new JSONObject();
        input.put("messages", new JSONObject[]{
                new JSONObject().fluentPut("role", "user").fluentPut("content", message)
        });
        body.put("input", input);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation"))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toJSONString()))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject result = JSONObject.parseObject(response.body());
            String answer = result.getJSONObject("output").getString("text");

            // 保存到 Redis（必须开 Redis）
            stringRedisTemplate.opsForList().rightPush("chat:session:" + sessionId, message);

            return new ChatResponseVO(sessionId, message, answer);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("AI调用失败");
        }
    }
}