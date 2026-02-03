package com.rajat.problemms.dto.ui;

public record ComputedElementStyle(
    String tag,
    String role,
    BoundingBox box,
    StyleSignals style
) {}
