package com.example.demo.controller;

import com.example.demo.service.ChatbotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ChatController {

    private final ChatbotService chatbotService;

    public ChatController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat"; // Thymeleaf template
    }

    @PostMapping("/chat")
    @ResponseBody
    public String getChatResponse(@RequestParam String userMessage) {
        return chatbotService.getAnswer(userMessage);
    }
}
