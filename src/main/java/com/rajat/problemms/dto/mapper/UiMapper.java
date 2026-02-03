package com.rajat.problemms.dto.mapper;

import com.rajat.problemms.dto.UiEvaluationRequest;
import com.rajat.problemms.dto.ui.*;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UiMapper {

    public static RenderedUIArtifacts toRecord(UiEvaluationRequest request) {
        if (request == null) return null;

        // 1. Map Viewport
        Viewport viewport = null;
        if (request.getMetadata() != null && request.getMetadata().getViewport() != null) {
            var vp = request.getMetadata().getViewport();
            viewport = new Viewport(vp.getWidth(), vp.getHeight());
        }

        // 2. Map Artifacts (DOM & Screenshot)
        DomSnapshot dom = null;
        ScreenshotRef screenshot = null;
        List<ComputedElementStyle> styles = Collections.emptyList();

        if (request.getArtifacts() != null) {
            var art = request.getArtifacts();

            dom = new DomSnapshot(art.getDom());

            // Assuming default dimensions for ScreenshotRef as source doesn't provide them
            screenshot = new ScreenshotRef(
                    art.getScreenshot(),
                    viewport != null ? viewport.width() : 0,
                    viewport != null ? viewport.height() : 0
            );

            // 3. Map CSS Nodes to ComputedElementStyle
            if (art.getCss() != null) {
                styles = art.getCss().stream()
                        .map(UiMapper::mapToStyle)
                        .collect(Collectors.toList());
            }
        }

        // 4. Parse Timestamp
        Instant capturedAt = null;
        if (request.getMetadata() != null && request.getMetadata().getCapturedAt() != null) {
            try {
                capturedAt = Instant.parse(request.getMetadata().getCapturedAt());
            } catch (Exception e) {
                // Fallback or log error
                capturedAt = Instant.now();
            }
        }

        return new RenderedUIArtifacts(
                viewport,
                dom,
                styles,
                screenshot,
                capturedAt
        );
    }

    private static ComputedElementStyle mapToStyle(UiEvaluationRequest.CssNode node) {
        // Mapping logic for BoundingBox and StyleSignals would go here.
        // Since the source Map<String, String> is flat, you'll likely need
        // a helper to extract specific keys into your StyleSignals record.
        return new ComputedElementStyle(
                node.getTag(),
                null, // Role mapping logic here
                null, // BoundingBox mapping logic here
                null  // StyleSignals mapping logic here
        );
    }
}
