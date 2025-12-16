package com.stackroute.springaisample.controller;

import org.springframework.beans.factory.annotation.Autowired;
//import all packages
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.stackroute.springaisample.service.ChatService;

@RestController
public class ChatController {
    @Autowired
    ChatService chatService;

    //postmapping with String which will return response from chatservice
    @PostMapping("/chat")
    public String chat(@RequestBody String userInput) {
        return chatService.getChatResponse(userInput);
    }
}
