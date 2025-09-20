package com.example.demo.controller;

import com.example.demo.entity.AcceptedClient;
import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.Users;
import com.example.demo.service.ChatService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String chatPage(Model model, @AuthenticationPrincipal UserDetails principal,
                           @RequestParam(value = "clientId", required = false) Long clientId) {

        Users lawyer = userService.findByEmail(principal.getUsername());
        List<AcceptedClient> clients = chatService.getAcceptedClientsForLawyer(lawyer);
        model.addAttribute("clients", clients);

        if (clientId != null) {
            AcceptedClient selectedClient = clients.stream()
                    .filter(c -> c.getId().equals(clientId))
                    .findFirst()
                    .orElse(null);
            if (selectedClient != null) {
                List<ChatMessage> messages = chatService.getMessages(selectedClient);
                model.addAttribute("selectedClient", selectedClient);
                model.addAttribute("messages", messages);
            }
        }
        return "lawyerChat";
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam Long clientId,
                              @RequestParam String message,
                              @AuthenticationPrincipal UserDetails principal) {

        Users lawyer = userService.findByEmail(principal.getUsername());
        AcceptedClient client = chatService.getAcceptedClientsForLawyer(lawyer)
                .stream().filter(c -> c.getId().equals(clientId)).findFirst().orElse(null);

        if (client != null && !message.isEmpty()) {
            chatService.sendMessage(client, message, true);
        }
        return "redirect:/chat?clientId=" + clientId;
    }
}
