package com.rajat.problemms.dto;

public record RubricResponse(
    String id,
    String service,
    String dimensions,
    Integer scoreMin,
    Integer scoreMax
) {}

