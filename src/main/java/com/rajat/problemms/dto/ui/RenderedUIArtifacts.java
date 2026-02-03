package com.rajat.problemms.dto.ui;

import java.time.Instant;
import java.util.List;

public record RenderedUIArtifacts(
        Viewport viewport,
        DomSnapshot dom,
        List<ComputedElementStyle> styles,
        ScreenshotRef screenshot,
        Instant capturedAt
) {}

