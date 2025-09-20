//package com.example.demo.controller;
//import java.util.HashMap;
//import java.util.Map;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import com.example.demo.service.OpenAIService;
//
//@Controller
//public class OpenAIController {
//
//    private final OpenAIService openAIService;
//
//    public OpenAIController(OpenAIService openAIService) {
//        this.openAIService = openAIService;
//    }
//
//    // Form submit (Thymeleaf version)
//    @PostMapping("/ask")
//    public String askAI(@RequestParam("q") String question, Model model) {
//        try {
//            String answer = openAIService.getResponse(question);
//            model.addAttribute("question", question);
//            model.addAttribute("answer", answer);
//        } catch (Exception e) {
//            model.addAttribute("error", "Error: " + e.getMessage());
//        }
//        return "chat"; // return to Thymeleaf page (chat.html)
//    }
//
//    // REST endpoint (JS fetch version)
//    @PostMapping("/api/openai/ask")
//    @ResponseBody
//    public Map<String, String> askAIJson(@RequestBody Map<String, String> body) {
//        String question = body.get("message");
//        Map<String, String> response = new HashMap<>();
//        try {
//            String answer = openAIService.getResponse(question);
//            response.put("reply", answer);
//        } catch (Exception e) {
//            response.put("error", e.getMessage());
//        }
//        return response;
//    }
//}
