package com.example.demo.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class ChatbotService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String OPENAI_API_KEY = "YOUR_API_KEY_HERE";

    private final KnowledgeBaseService kbService;

    public ChatbotService(KnowledgeBaseService kbService) {
        this.kbService = kbService;
    }
    public String getAnswer(String question) {
        // Use kbService and question
        List<String> contextList = kbService.findRelevantContext(question);
        String context = contextList.isEmpty() ? "" : contextList.get(0);

        String apiUrl = "https://api.openai.com/v1/chat/completions";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(OPENAI_API_KEY);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4o-mini");
        body.put("messages", List.of(
                Map.of("role", "system", "content", "You are a legal assistant specializing in Nepal’s Constitution. Always cite the relevant article if available."),
                Map.of("role", "user", "content", "Context: " + context + "\n\nQuestion: " + question)
        ));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);

        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
        return (String) message.get("content");
    }

}
