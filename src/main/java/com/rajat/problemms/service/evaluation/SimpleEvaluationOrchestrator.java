package com.rajat.problemms.service.evaluation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajat.problemms.dto.EvaluationRequest;
import com.rajat.problemms.dto.EvaluationResultResponse;
import com.rajat.problemms.dto.mapper.UiMapper;
import com.rajat.problemms.dto.ui.EvaluationContext;
import com.rajat.problemms.dto.ui.RenderedUIArtifacts;
import com.rajat.problemms.dto.ui.ScreenshotRef;
import com.rajat.problemms.model.ProblemKey;
import com.rajat.problemms.repository.ProblemRepository;
import com.rajat.problemms.service.AIEvaluationService;
import com.rajat.problemms.service.ui.EvaluationContextBuilder;
import com.rajat.problemms.service.ui.UIFeatureExtractor;
import com.rajat.problemms.util.UIEvaluationPrompt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;

import static com.rajat.problemms.util.EvaluationResultUtil.extractJson;

@Slf4j
@Service
public class SimpleEvaluationOrchestrator implements EvaluationOrchestrator {

    private final ProblemRepository problemRepo;
    private final AIEvaluationService aiService;
    private final UIFeatureExtractor extractor;
    private final EvaluationContextBuilder contextBuilder;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SimpleEvaluationOrchestrator(ProblemRepository problemRepo, AIEvaluationService aiService, UIFeatureExtractor extractor, EvaluationContextBuilder contextBuilder) {
        this.problemRepo = problemRepo;
        this.aiService = aiService;
        this.extractor = extractor;
        this.contextBuilder = contextBuilder;
    }

    @Override
    public EvaluationResultResponse evaluate(EvaluationRequest request) throws JsonProcessingException {
        log.info("Request = {}", request);
        return judge(request.problemId(), request.problemVersion(), UiMapper.toRecord(request.uiArtifacts()));
    }

    public EvaluationResultResponse judge(String problemId, int version, RenderedUIArtifacts artifacts) throws JsonProcessingException {
        // 1. Get the Problem
        var problem = problemRepo.findById(new ProblemKey(problemId, version)).orElseThrow();
        log.info("Artifacts -> {}", artifacts);
        // 2. Extract UI Signals
        var uiSnapshot = extractor.extract(artifacts);

        EvaluationContext context =
                contextBuilder.build(problem, null, uiSnapshot);

        // 3. Ask AI to Judge
        String verdict = aiService.evaluate(
                UIEvaluationPrompt.SYSTEM_PROMPT,
                UIEvaluationPrompt.buildUserPrompt(objectMapper.writeValueAsString(context)),
                decodeScreenshot(artifacts.screenshot())
        );

        // 4. Map directly to response
        return parseVerdict(verdict);
    }

    private byte[] decodeScreenshot(ScreenshotRef screenshot) {
        if (screenshot == null || screenshot.base64Png().isBlank()) return null;

        String base64Image = screenshot.base64Png().split(",")[1];
        return Base64.getDecoder().decode(base64Image);
    }

    private EvaluationResultResponse parseVerdict(String rawAiOutput) {
        try {
            // 1. Clean the string (removes ```json or leading text)
            String json = extractJson(rawAiOutput);
            // 3. Return the DTO
            return objectMapper.readValue(json, EvaluationResultResponse.class);
        } catch (Exception e) {
            log.error("AI returned unparseable junk: {}", rawAiOutput);
            return new EvaluationResultResponse(0, "Error parsing judge verdict.", List.of(), List.of());
        }
    }
}

