package com.rajat.problemms.dto;

import java.util.List;

public record ResolutionResult(
    boolean resolved,
    List<String> unmetRequirements
) {}
