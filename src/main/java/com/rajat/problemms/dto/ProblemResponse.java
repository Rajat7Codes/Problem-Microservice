package com.rajat.problemms.dto;

public record ProblemResponse(
    String id,
    Integer version,
    String title,
    String intent,
    String status
) {}

