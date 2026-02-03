package com.rajat.problemms.dto.ui;

import java.util.Map;

public record RubricContext(
        String rubricId,
        String service,
        Map<String, Double> weights,
        int scoreMin,
        int scoreMax
) {}

