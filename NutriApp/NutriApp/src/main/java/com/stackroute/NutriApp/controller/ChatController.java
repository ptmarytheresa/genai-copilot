package com.stackroute.NutriApp.controller;

import com.stackroute.NutriApp.model.ChatRequest;
import com.stackroute.NutriApp.model.ChatResponse;
import com.stackroute.NutriApp.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    // define an endpoint /ask for the ChatService
    @Autowired
    ChatService chatService;

    // need mapping for ChatService getChatResponse method


    @PostMapping("/ask")
    // returns the responseentity object which has  ChatResponse from the chatService
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest chatRequest) {
        ChatResponse chatResponse = chatService.getChatResponse(chatRequest);
        return new ResponseEntity<>(chatResponse, HttpStatus.OK);
    }


}
