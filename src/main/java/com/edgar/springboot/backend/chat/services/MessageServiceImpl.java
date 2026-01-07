package com.edgar.springboot.backend.chat.services;

import java.util.ArrayList;
import java.util.List;
import com.edgar.springboot.backend.chat.models.Message;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService{
    private final List<Message> messages = new ArrayList<>();

    @Override
    public List<Message> findAll() {
        return messages;
    }

    @Override
    public void save(Message message) {
        messages.add(message);
    }
}
