package com.rajat.problemms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.rajat.problemms.dto.UiEvaluationRequest;
import com.rajat.problemms.service.evaluation.EvaluationOrchestrator;
import com.rajat.problemms.dto.EvaluationRequest;
import com.rajat.problemms.dto.EvaluationResultResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/evaluations")
@CrossOrigin
public class EvaluationController {

    private final EvaluationOrchestrator orchestrator;

    public EvaluationController(EvaluationOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping
    public EvaluationResultResponse evaluate(@RequestBody EvaluationRequest request) throws JsonProcessingException {
        return orchestrator.evaluate(request);
    }
}

