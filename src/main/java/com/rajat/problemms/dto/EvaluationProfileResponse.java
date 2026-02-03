package com.rajat.problemms.dto;

import java.util.UUID;

public record EvaluationProfileResponse(
    UUID id,
    String problemId,
    Integer problemVersion,
    String service,
    String rubricId
) {}

