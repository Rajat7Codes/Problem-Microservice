package com.rajat.problemms.service.ui;

import com.rajat.problemms.dto.ui.*;
import com.rajat.problemms.dto.ui.enums.CTAPosition;
import com.rajat.problemms.dto.ui.enums.ContentDensity;
import com.rajat.problemms.dto.ui.enums.LayoutStructure;
import com.rajat.problemms.dto.ui.enums.PrimaryFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class DefaultUIFeatureExtractor implements UIFeatureExtractor {

    private final Logger logger = LoggerFactory.getLogger(DefaultUIFeatureExtractor.class);

    @Override
    public UIInputSnapshot extract(RenderedUIArtifacts artifacts) {

        InteractionSignals interaction = extractInteractionSignals(artifacts);
        VisualHierarchySignals hierarchy = extractVisualHierarchy(artifacts);
        LayoutSignals layout = extractLayoutSignals(artifacts);

        UIInputSnapshot uiInputSnapshot = new UIInputSnapshot(
                layout,
                hierarchy,
                interaction,
                AccessibilitySignals.empty(),
                TrustSignals.empty()
        );


        logger.debug("UIInputSnapshot: {}", uiInputSnapshot);
        return uiInputSnapshot;
    }

    private InteractionSignals extractInteractionSignals(RenderedUIArtifacts artifacts) {

        int buttons = 0;
        int inputs = 0;
        int links = 0;

        for (ComputedElementStyle el : artifacts.styles()) {
            if (el.style() == null || !el.style().isVisible()) continue;

            switch (el.tag().toLowerCase()) {
                case "button" -> buttons++;
                case "input", "textarea", "select" -> inputs++;
                case "a" -> links++;
            }
        }

        boolean hasForm = inputs > 0;

        return new InteractionSignals(buttons, inputs, links, hasForm);
    }

    private VisualHierarchySignals extractVisualHierarchy(RenderedUIArtifacts artifacts) {

        ComputedElementStyle primaryCTA = null;

        for (ComputedElementStyle el : artifacts.styles()) {
            if (el.style() == null) continue;
            if (!el.style().isVisible()) continue;
            if (!el.style().isClickable()) continue;
            if (!el.style().isPrimaryCandidate()) continue;

            if (primaryCTA == null ||
                    area(el.box()) > area(primaryCTA.box())) {
                primaryCTA = el;
            }
        }

        boolean hasCTA = primaryCTA != null;
        CTAPosition position = detectCTAPosition(primaryCTA, artifacts.viewport());

        int headingLevels = countHeadingLevels(artifacts);

        return new VisualHierarchySignals(hasCTA, position, headingLevels);
    }

    private CTAPosition detectCTAPosition(
            ComputedElementStyle cta,
            Viewport viewport
    ) {
        if (cta == null) return CTAPosition.NOT_DETECTED;

        int foldY = viewport.height();

        return cta.box().y() < foldY
                ? CTAPosition.ABOVE_FOLD
                : CTAPosition.BELOW_FOLD;
    }

    private int countHeadingLevels(RenderedUIArtifacts artifacts) {

        Set<String> levels = new HashSet<>();

        for (ComputedElementStyle el : artifacts.styles()) {
            if (el.tag().matches("h[1-6]")) {
                levels.add(el.tag());
            }
        }

        return levels.size();
    }

    private LayoutSignals extractLayoutSignals(RenderedUIArtifacts artifacts) {

        Set<Integer> xClusters = new HashSet<>();

        for (ComputedElementStyle el : artifacts.styles()) {
            if (el.style() == null) continue;
            if (!el.style().isVisible()) continue;
            if (el.box().width() < 100) continue;

            xClusters.add(el.box().x());
        }

        LayoutStructure structure =
                xClusters.size() <= 2
                        ? LayoutStructure.SINGLE_COLUMN
                        : LayoutStructure.TWO_COLUMN;

        ContentDensity density = estimateDensity(artifacts);

        return new LayoutSignals(
                structure,
                density,
                PrimaryFlow.TOP_DOWN
        );
    }

    private ContentDensity estimateDensity(RenderedUIArtifacts artifacts) {

        int elementCount = artifacts.styles().size();
        int viewportArea =
                artifacts.viewport().width()
                        * artifacts.viewport().height();

        int avgElementArea =
                viewportArea / Math.max(1, elementCount);

        if (avgElementArea > 120_000) return ContentDensity.LOW;
        if (avgElementArea > 50_000) return ContentDensity.MEDIUM;
        return ContentDensity.HIGH;
    }

    private int area(BoundingBox box) {
        return box.width() * box.height();
    }
}

