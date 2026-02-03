package com.rajat.problemms.dto.ui;

import com.rajat.problemms.dto.ui.enums.ContentDensity;
import com.rajat.problemms.dto.ui.enums.LayoutStructure;
import com.rajat.problemms.dto.ui.enums.PrimaryFlow;

public record LayoutSignals(
    LayoutStructure structure,
    ContentDensity density,
    PrimaryFlow flow
) {}

