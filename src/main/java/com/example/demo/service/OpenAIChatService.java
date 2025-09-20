//package com.example.demo.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.entity.ChatMessage;
//import com.theokanning.openai.OpenAiService;
//import com.theokanning.openai.completion.chat.ChatCompletionRequest;
//
//
//
//@Service
//public class OpenAIChatService {
//
//    private final OpenAiService openAiService;
//
//    public OpenAIChatService(@Value("${openai.api.key}") String apiKey) {
//        this.openAiService = new OpenAiService(apiKey);
//    }
//
//    public String getResponse(String userQuery) {
//        ChatMessage message = new ChatMessage("user", userQuery);
//
//        ChatCompletionRequest request = ChatCompletionRequest.builder()
//                .model("gpt-3.5-turbo")
//                .messages(List.of(message))
//                .maxTokens(500)
//                .build();
//
//        return openAiService.createChatCompletion(request)
//                .getChoices()
//                .get(0)
//                .getMessage()
//                .getContent();
//    }
//}
