package com.stackroute.springaisample.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class ChatService {


    // Service methods to interact with ChatClient will be implemented here
    @Autowired
    ChatClient chatClient;
    public String getChatResponse(String userInput) {
     return    chatClient.prompt(userInput).call().content();

    }
}
