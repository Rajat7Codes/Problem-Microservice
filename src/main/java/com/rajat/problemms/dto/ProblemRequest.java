package com.rajat.problemms.dto;

public record ProblemRequest(
    String id,
    Integer version,
    String title,
    String intent,
    String context,
    String successCriteria,
    String evaluationFocus,
    String status
) {}

