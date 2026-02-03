package com.rajat.problemms.dto.ui;

import com.rajat.problemms.dto.ui.enums.CTAPosition;

public record VisualHierarchySignals(
    boolean hasClearPrimaryCTA,
    CTAPosition ctaPosition,
    int headingLevelsDetected
) {}
