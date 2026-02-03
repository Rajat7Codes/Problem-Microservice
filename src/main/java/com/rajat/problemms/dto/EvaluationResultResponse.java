package com.rajat.problemms.dto;

import java.util.List;

public record EvaluationResultResponse(
        int score,
        String summary,
        List<String> issues,
        List<String> suggestions
) {}
