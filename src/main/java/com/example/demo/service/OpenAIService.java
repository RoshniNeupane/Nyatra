//package com.example.demo.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import okhttp3.*;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import java.io.IOException;
//
//@Service
//public class OpenAIService {
//
//    @Value("${openai.api.key}")
//    private String apiKey;
//
//    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";
//
//    private final OkHttpClient client = new OkHttpClient();
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public String getResponse(String prompt) throws IOException {
//        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
//
//        String requestBodyJson = "{\n" +
//                "  \"model\": \"gpt-3.5-turbo\",\n" +
//                "  \"messages\": [{\"role\": \"user\", \"content\": \"" + prompt + "\"}]\n" +
//                "}";
//
//        // ✅ Correct usage (OkHttp3 style: mediaType first, then string)
//        RequestBody body = RequestBody.create(mediaType, requestBodyJson);
//
//        Request request = new Request.Builder()
//                .url(OPENAI_API_URL)
//                .post(body)
//                .addHeader("Authorization", "Bearer " + apiKey)
//                .addHeader("Content-Type", "application/json")
//                .build();
//
//        try (Response response = client.newCall(request).execute()) {
//            if (!response.isSuccessful()) {
//                throw new IOException("Unexpected code " + response);
//            }
//
//            JsonNode jsonNode = mapper.readTree(response.body().string());
//            return jsonNode.get("choices").get(0).get("message").get("content").asText();
//        }
//    }
//}
