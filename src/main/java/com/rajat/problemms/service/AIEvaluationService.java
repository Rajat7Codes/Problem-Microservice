package com.rajat.problemms.service;

import com.rajat.problemms.ai.AIClient;
import com.rajat.problemms.dto.ai.AIRequest;
import com.rajat.problemms.dto.ai.AIResponse;
import org.springframework.stereotype.Service;

@Service
public class AIEvaluationService {

    private final AIClient client;

    public AIEvaluationService(AIClient client) {
        this.client = client;
    }

    public String evaluate(
            String systemPrompt,
            String userPrompt,
            byte[] screenshot
    ) {
        AIRequest request = AIRequest.builder()
                .system(systemPrompt)
                .user(userPrompt)
                .image(screenshot)
                .build();

        AIResponse response = client.execute(request);

        if (!response.successful()) {
            throw new IllegalStateException(
                    "AI evaluation failed: " + response.error()
            );
        }

        return response.content();
    }
}

