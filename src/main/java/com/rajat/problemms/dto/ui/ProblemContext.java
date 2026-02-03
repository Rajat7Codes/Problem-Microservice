package com.rajat.problemms.dto.ui;

import java.util.List;
import java.util.Map;

public record ProblemContext(
        String problemId,
        int version,
        String title,
        String intent,
        Map<String, Object> constraints,
        List<String> evaluationFocus
) {}

