package com.rajat.problemms.service.ui;

import com.rajat.problemms.dto.ui.RenderedUIArtifacts;
import com.rajat.problemms.dto.ui.UIInputSnapshot;

public interface UIFeatureExtractor {
    UIInputSnapshot extract(RenderedUIArtifacts artifacts);
}
