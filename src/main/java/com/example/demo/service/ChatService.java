package com.example.demo.service;

import com.example.demo.entity.AcceptedClient;
import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.Users;
import com.example.demo.repository.AcceptedClientRepository;
import com.example.demo.repository.ChatMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final AcceptedClientRepository clientRepo;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    public ChatService(AcceptedClientRepository clientRepo) {
        this.clientRepo = clientRepo;
    }

    public List<AcceptedClient> getAcceptedClientsForLawyer(Users lawyer) {
        return clientRepo.findByLawyer(lawyer);
    }

    public void sendMessage(AcceptedClient client, String message, boolean fromLawyer) {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setAcceptedClient(client);
        chatMessage.setMessage(message);
        chatMessage.setFromLawyer(fromLawyer);
        chatMessage.setTimestamp(LocalDateTime.now());
        chatMessageRepository.save(chatMessage);
    }

    public List<ChatMessage> getMessages(AcceptedClient client) {
        return chatMessageRepository.findByAcceptedClientOrderByTimestampAsc(client);
    }

    public void markRead(AcceptedClient client) {
        client.setUnread(0);
        clientRepo.save(client);
    }
}
