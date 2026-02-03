package com.rajat.problemms.service.evaluation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajat.problemms.dto.EvaluationRequest;
import com.rajat.problemms.dto.EvaluationResultResponse;
import com.rajat.problemms.dto.ResolutionResult;
import com.rajat.problemms.dto.ui.EvaluationContext;
import com.rajat.problemms.dto.ui.RenderedUIArtifacts;
import com.rajat.problemms.dto.ui.UIInputSnapshot;
import com.rajat.problemms.model.EvaluationProfile;
import com.rajat.problemms.model.Problem;
import com.rajat.problemms.model.ProblemKey;
import com.rajat.problemms.model.Rubric;
import com.rajat.problemms.repository.EvaluationProfileRepository;
import com.rajat.problemms.repository.ProblemRepository;
import com.rajat.problemms.repository.RubricRepository;
import com.rajat.problemms.service.AIEvaluationService;
import com.rajat.problemms.service.ui.EvaluationContextBuilder;
import com.rajat.problemms.service.ui.ProblemResolutionEvaluator;
import com.rajat.problemms.service.ui.UIFeatureExtractor;
import com.rajat.problemms.util.EvaluationResultUtil;
import com.rajat.problemms.util.UIEvaluationPrompt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static com.rajat.problemms.util.EvaluationResultUtil.applyResolutionCap;

//@Slf4j
//@Service
//public class DeepEvaluationOrchestrator {
//
//    private ObjectMapper objectMapper = new ObjectMapper();
//
//    private final UIFeatureExtractor extractor;
//    private final EvaluationContextBuilder contextBuilder;
//    private final AIEvaluationService aiService;
//    private final ProblemResolutionEvaluator problemResolutionEvaluator;
//
//    private final ProblemRepository problemRepository;
//    private final RubricRepository rubricRepository;
//    private final EvaluationProfileRepository profileRepository;
//
//    public DeepEvaluationOrchestrator(UIFeatureExtractor extractor, EvaluationContextBuilder contextBuilder, AIEvaluationService aiService, ProblemResolutionEvaluator problemResolutionEvaluator, ProblemRepository problemRepository, RubricRepository rubricRepository, EvaluationProfileRepository profileRepository) {
//        this.extractor = extractor;
//        this.contextBuilder = contextBuilder;
//        this.aiService = aiService;
//        this.problemResolutionEvaluator = problemResolutionEvaluator;
//        this.problemRepository = problemRepository;
//        this.rubricRepository = rubricRepository;
//        this.profileRepository = profileRepository;
//    }
//
//    public EvaluationResultResponse evaluate(EvaluationRequest request) {
//
//        // Resolve problem
//        Problem problem = problemRepository.findById(
//                new ProblemKey(request.problemId(), request.problemVersion())
//        ).orElseThrow();
//
//        // Resolve evaluation profile
//        EvaluationProfile profile =
//                profileRepository.findByProblemIdAndProblemVersionAndService(
//                        request.problemId(),
//                        request.problemVersion(),
//                        request.service()
//                ).orElseThrow();
//
//        // Load rubric
//        Rubric rubric = rubricRepository
//                .findById(profile.getRubricId())
//                .orElseThrow();
//
//        // Extract semantic UI snapshot
//        UIInputSnapshot snapshot =
//                extractor.extract(request.uiArtifacts());
//
//        // Build evaluation context
//        EvaluationContext context =
//                contextBuilder.build(problem, rubric, snapshot);
//
//        // Build prompts
//        String systemPrompt = UIEvaluationPrompt.SYSTEM_PROMPT;
//        String userPrompt =
//                UIEvaluationPrompt.buildUserPrompt(toJson(context));
//
//        // Call AI
//        String rawOutput =
//                aiService.evaluate(
//                        systemPrompt,
//                        userPrompt,
//                        decodeScreenshot(request.uiArtifacts())
//                );
//        log.info( "Raw AI Output -> {}", rawOutput);
//
//        // Normalize output
//        EvaluationResultResponse result =
//                EvaluationResultUtil.normalize(rawOutput, rubric);
//
//        ResolutionResult resolution =
//                problemResolutionEvaluator.evaluate(problem, snapshot);
//
//        int finalScore =
//                applyResolutionCap(result.score(), resolution, rubric);
//
//        return new EvaluationResultResponse(
//                finalScore,
//                result.summary(),
//                mergeIssues(result.issues(), resolution.unmetRequirements()),
//                result.suggestions()
//        );
//    }
//
//    private byte[] decodeScreenshot(RenderedUIArtifacts artifacts) {
//        if (artifacts.screenshot() == null) return null;
//        return Base64.getDecoder().decode(
//                artifacts.screenshot().base64Png()
//        );
//    }
//
//    private String toJson(Object obj) {
//        try {
//            return objectMapper.writeValueAsString(obj);
//        } catch (Exception e) {
//            throw new IllegalStateException("Failed to serialize context", e);
//        }
//    }
//
//    private List<String> mergeIssues(
//            List<String> aiIssues,
//            List<String> unmetRequirements
//    ) {
//        List<String> merged = new ArrayList<>();
//
//        if (aiIssues != null) {
//            merged.addAll(aiIssues);
//        }
//
//        if (unmetRequirements != null) {
//            merged.addAll(unmetRequirements);
//        }
//
//        return merged.stream()
//                .distinct()
//                .limit(10)
//                .toList();
//    }
//}
//
