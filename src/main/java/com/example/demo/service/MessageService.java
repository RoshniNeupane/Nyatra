package com.example.demo.service;
import com.example.demo.entity.Message;
import com.example.demo.entity.Users;
import com.example.demo.repository.MessageRepository;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public void sendMessage(Users lawyer, String content) {
        Message msg = new Message();
        msg.setLawyer(lawyer);
        msg.setContent(content);
        messageRepository.save(msg);
    }
}
