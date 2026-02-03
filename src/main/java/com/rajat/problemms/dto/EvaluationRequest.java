package com.rajat.problemms.dto;

public record EvaluationRequest(
        String problemId,
        int problemVersion,
        String service,
        UiEvaluationRequest uiArtifacts
) {
}

