//package com.example.demo.controller;
//
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import com.example.demo.service.OpenAIChatService;
//
//@Controller
//public class KnowledgeBaseController {
//
//    private final OpenAIChatService openAIChatService;
//
//    public KnowledgeBaseController(OpenAIChatService openAIChatService) {
//        this.openAIChatService = openAIChatService;
//    }
//
//    @GetMapping("/ask")
//    public String askQuestion(@RequestParam("q") String question, Model model) {
//        String answer = openAIChatService.getResponse(question);
//        model.addAttribute("question", question);
//        model.addAttribute("answer", answer);
//        return "ask"; // your Thymeleaf page
//    }
//}
