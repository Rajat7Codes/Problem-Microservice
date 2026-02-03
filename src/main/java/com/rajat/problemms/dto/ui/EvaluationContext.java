package com.rajat.problemms.dto.ui;

public record EvaluationContext(
        ProblemContext problem,
        RubricContext rubric,
        UIInputSnapshot ui
) {}
