package com.rajat.problemms.dto.ui;

public record AccessibilitySignals(
        boolean potentialContrastIssues,
        boolean smallTextDetected,
        boolean ariaLabelsPresent
) {
    public static AccessibilitySignals empty() {
        return new AccessibilitySignals(false, false, false);
    }
}

