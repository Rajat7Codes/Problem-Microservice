package com.rajat.problemms.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajat.problemms.dto.EvaluationResultResponse;
import com.rajat.problemms.dto.ResolutionResult;
import com.rajat.problemms.model.Rubric;

import java.util.List;
import java.util.Map;

@SuppressWarnings("unchecked")
public class EvaluationResultUtil {

    private final static ObjectMapper objectMapper = new ObjectMapper();

    public static EvaluationResultResponse normalize(
            String rawAiOutput,
            Rubric rubric
    ) {
        String json = extractJson(rawAiOutput);
        Map<String, Object> data = parseJson(json);

        int score = normalizeScore(data.get("score"), rubric);
        String summary = normalizeSummary(data.get("summary"));
        List<String> issues = normalizeList(data.get("issues"));
        List<String> suggestions = normalizeList(data.get("suggestions"));

        return new EvaluationResultResponse(
                score,
                summary,
                issues,
                suggestions
        );
    }

    public static int applyResolutionCap(int aiScore, ResolutionResult resolution, Rubric rubric) {
        if (resolution.resolved()) {
            return aiScore;
        }
        // If it failed resolution, slash the score by 50% or floor it to Min
        return Math.max(rubric.getScoreMin(), aiScore / 2);
    }

    public static String extractJson(String raw) {
        int start = raw.indexOf('{');
        int end = raw.lastIndexOf('}');

        if (start == -1 || end == -1 || start >= end) {
            throw new IllegalArgumentException("No JSON object found in AI output");
        }

        return raw.substring(start, end + 1);
    }

    private static Map<String, Object> parseJson(String json) {
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JSON from AI", e);
        }
    }

    private static int normalizeScore(Object value, Rubric rubric) {
        int aiRawScore = (int) Double.parseDouble(value.toString());
        int min = rubric.getScoreMin();
        int max = rubric.getScoreMax();

        // Treat AI raw score as a percentage
        double percentage = aiRawScore / 100.0;
        return (int) (min + (percentage * (max - min)));
    }

    private static String normalizeSummary(Object value) {
        if (value == null) return "No summary provided.";
        return value.toString().trim();
    }

    private static List<String> normalizeList(Object value) {
        if (!(value instanceof List<?> list)) {
            return List.of();
        }

        return list.stream()
                .map(Object::toString)
                .filter(s -> !s.isBlank())
                .limit(10)
                .toList();
    }
}

