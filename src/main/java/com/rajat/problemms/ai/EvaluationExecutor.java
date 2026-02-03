package com.rajat.problemms.ai;

import com.google.genai.Client;
import com.google.genai.types.*;
import com.rajat.problemms.dto.ai.AIRequest;
import com.rajat.problemms.dto.ai.AIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationExecutor implements AIClient {

    private final Client client;
    private static final String MODEL_NAME = "gemini-2.5-flash-lite";

    @Override
    public AIResponse execute(AIRequest request) {
        try {
            List<Part> userParts = new ArrayList<>();
            // 1. Prepare Content Parts
            Part textPart = Part.builder()
                    .text(request.userPrompt())
                    .build();
            userParts.add(textPart);

            if (request.image() != null) {
                Part imagePart = Part.builder()
                        .inlineData(
                                Blob.builder()
                                        .mimeType("image/png")
                                        .data(request.image())
                                        .build())
                        .build();
                userParts.add(imagePart);
            }

            // 2. Configure the User Content
            Content content = Content.builder()
                    .role("user")
                    .parts(userParts)
                    .build();

            // 3. Configure the System Prompt and request
            GenerateContentConfig config = GenerateContentConfig.builder()
                    .systemInstruction(Content.builder()
                            .parts(List.of(Part.builder().text(request.systemPrompt()).build()))
                            .build())
                    .build();

            // 4. Generate Content
            GenerateContentResponse response = client.models.generateContent(
                    MODEL_NAME,
                    Collections.singletonList(content),
                    config
            );

            return new AIResponse(true, response.text(), null);
        } catch (Exception e) {
            e.printStackTrace();
            return new AIResponse(false, null, "Gemini Error: " + e.getMessage());
        }
    }
}