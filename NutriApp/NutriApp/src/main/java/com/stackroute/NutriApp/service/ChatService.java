package com.stackroute.NutriApp.service;

import com.stackroute.NutriApp.model.ChatRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import com.stackroute.NutriApp.model.ChatResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ChatService {

    private static final String API_URL = "https://router.huggingface.co/v1/chat/completions";
    private static final String BEARER_TOKEN = "Your-Token";

    public ChatResponse getChatResponse(ChatRequest userMessage) {
        RestTemplate restTemplate = new RestTemplate();

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(BEARER_TOKEN);

        // Create request body
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek-ai/DeepSeek-R1:fastest");

        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", userMessage.getPrompt());

        requestBody.put("messages", new Map[]{message});

        // Create HTTP entity
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // Make the API call
        ResponseEntity<ChatResponse> response = restTemplate.exchange(
                API_URL,
                HttpMethod.POST,
                entity,
                ChatResponse.class
        );

        // Return the response body
        return response.getBody();
    }
}