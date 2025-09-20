//package com.example.demo.controller;
//
//import com.example.demo.service.OpenAIServiceWrapper;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class AIController {
//
//    private final OpenAIServiceWrapper openAIService;
//
//    public AIController(OpenAIServiceWrapper openAIService) {
//        this.openAIService = openAIService;
//    }
//
//    @GetMapping("/ask")
//    public String askAI(@RequestParam String question) {
//        return openAIService.getChatResponse(question);
//    }
//}
