package com.rajat.problemms.service.ui;

import com.rajat.problemms.dto.ResolutionResult;
import com.rajat.problemms.dto.ui.UIInputSnapshot;
import com.rajat.problemms.model.Problem;

public interface ProblemResolutionEvaluator {

    ResolutionResult evaluate(
            Problem problem,
            UIInputSnapshot snapshot
    );
}

