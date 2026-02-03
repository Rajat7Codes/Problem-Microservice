package com.rajat.problemms.service.ui;

import com.rajat.problemms.dto.ui.EvaluationContext;
import com.rajat.problemms.dto.ui.UIInputSnapshot;
import com.rajat.problemms.model.Problem;
import com.rajat.problemms.model.Rubric;

public interface EvaluationContextBuilder {
    EvaluationContext build(
            Problem problem,
            Rubric rubric,
            UIInputSnapshot snapshot
    );
}

