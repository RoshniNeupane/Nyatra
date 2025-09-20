package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class KnowledgeBaseService {

    private List<String> knowledgeBase;

    public KnowledgeBaseService() {
        knowledgeBase = new ArrayList<>();

        // Constitution-related knowledge
        knowledgeBase.add("The Constitution of Nepal guarantees fundamental rights such as equality, freedom of expression, freedom of religion, right to education, and right to health.");
        knowledgeBase.add("Article 16: Right to equality before law and equal protection.");
        knowledgeBase.add("Article 17: Right to freedom of thought, conscience, and religion.");
        knowledgeBase.add("Article 18: Right to freedom of opinion and expression.");
        knowledgeBase.add("Article 19: Right to education.");
        knowledgeBase.add("Article 20: Right to basic health services.");
        knowledgeBase.add("The Constitution ensures right to information, right against exploitation, and right to property.");
        knowledgeBase.add("It also guarantees the rights of marginalized groups, including women, Dalits, indigenous nationalities, and persons with disabilities.");
        knowledgeBase.add("The Constitution provides for social justice, proportional representation, and affirmative action in employment and education.");
        knowledgeBase.add("It establishes the framework for federal governance, separation of powers, and independent judiciary.");
        knowledgeBase.add("Citizens have the right to vote and participate in political processes as guaranteed by the Constitution.");
        knowledgeBase.add("Fundamental duties of citizens are also mentioned, including respecting the Constitution, promoting harmony, and protecting national assets.");
    }

    // Search for relevant entries based on query
    public List<String> findRelevantContext(String query) {
        List<String> result = new ArrayList<>();
        for (String entry : knowledgeBase) {
            if (entry.toLowerCase().contains(query.toLowerCase())) {
                result.add(entry);
            }
        }
        return result;
    }

    public List<String> getKnowledgeBase() {
        return knowledgeBase;
    }

    // Get an AI-style answer
    public String getAnswer(String query) {
        List<String> matches = findRelevantContext(query);
        if (matches.isEmpty()) {
            return "Sorry, no information available on this topic.";
        }
        return String.join("\n", matches);
    }
}
