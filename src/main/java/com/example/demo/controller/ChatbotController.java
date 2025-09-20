package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.entity.HmacUtil;

@Controller
public class ChatbotController {

    private static final String SECRET_KEY = "0mrv8fbzma6gxw1rof41iokb6n3yag05";

    @GetMapping("/chatbot")
    public String home(Model model) {

      
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userId = auth.getName(); 

        // Generate HMAC hash using secret key
        String hash = HmacUtil.generateHmacSHA256(SECRET_KEY, userId);

        // Pass values to Thymeleaf template
        model.addAttribute("userId", userId);
        model.addAttribute("hash", hash);

        return "chat"; // Thymeleaf template: src/main/resources/templates/index.html
    }
}