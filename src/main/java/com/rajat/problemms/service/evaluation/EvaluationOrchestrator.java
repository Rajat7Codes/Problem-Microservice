package com.rajat.problemms.service.evaluation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.rajat.problemms.dto.EvaluationRequest;
import com.rajat.problemms.dto.EvaluationResultResponse;

public interface EvaluationOrchestrator {
    EvaluationResultResponse evaluate(EvaluationRequest request) throws JsonProcessingException;
}

