package com.rajat.problemms.dto.ui;

public record UIInputSnapshot(
    LayoutSignals layout,
    VisualHierarchySignals visualHierarchy,
    InteractionSignals interaction,
    AccessibilitySignals accessibility,
    TrustSignals trust
) {}
