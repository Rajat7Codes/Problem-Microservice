package com.rajat.problemms.dto;

public record RubricRequest(
    String id,
    String service,
    String dimensions,
    Integer scoreMin,
    Integer scoreMax
) {}

