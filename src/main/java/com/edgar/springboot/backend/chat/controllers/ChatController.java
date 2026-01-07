package com.edgar.springboot.backend.chat.controllers;

import java.util.Date;
import java.util.List;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import com.edgar.springboot.backend.chat.models.Message;
import com.edgar.springboot.backend.chat.services.MessageService;

@Controller
public class ChatController {
    private String [] colors = {"red", "green", "blue", "magenta", "purple", "orange", "yellowgreen", "coral"};

    private final MessageService service;
    @Autowired
    private SimpMessagingTemplate websocket;

    public ChatController(MessageService service) {
        this.service = service;
    }

    @MessageMapping("/message")
    public void receiveMessage(Message message){
        message.setDate(new Date().getTime());
        if(message.getType().equals("NEW_USER")){
            message.setColor(this.colors[new Random().nextInt(colors.length)]);
            message.setText("nuevo usuario");
        }else{
            service.save(message);
        }
        websocket.convertAndSend("/chat/message", message);
    }

    @MessageMapping("/writing")
    public void isWriting(String username){
        websocket.convertAndSend("/chat/writing", username);
    }

       @MessageMapping("/history")
    public void getHistoryMessages(String clientId){
        websocket.convertAndSend("/chat/history/".concat(clientId), service.findAll());
    }
}

