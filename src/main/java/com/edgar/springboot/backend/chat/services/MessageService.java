package com.edgar.springboot.backend.chat.services;

import java.util.List;
import com.edgar.springboot.backend.chat.models.Message;

public interface MessageService {
    List<Message> findAll();
    void save(Message message); 
} 
