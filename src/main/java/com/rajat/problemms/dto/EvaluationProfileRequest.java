package com.rajat.problemms.dto;

public record EvaluationProfileRequest(
    String problemId,
    Integer problemVersion,
    String service,
    String rubricId
) {}
