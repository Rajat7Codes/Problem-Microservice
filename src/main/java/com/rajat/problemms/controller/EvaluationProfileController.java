package com.rajat.problemms.controller;

import com.rajat.problemms.dto.EvaluationProfileResponse;
import com.rajat.problemms.dto.EvaluationProfileRequest;
import com.rajat.problemms.dto.mapper.EvaluationProfileMapper;
import com.rajat.problemms.service.EvaluationProfileService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/evaluation/profiles")
public class EvaluationProfileController {
    private final EvaluationProfileService service;
    private final EvaluationProfileMapper mapper;

    public EvaluationProfileController(EvaluationProfileService service, EvaluationProfileMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public EvaluationProfileResponse create(@RequestBody EvaluationProfileRequest request) {
        return mapper.toResponse(service.create(request));
    }

    @GetMapping("/resolve")
    public EvaluationProfileResponse resolve(
            @RequestParam String problemId,
            @RequestParam Integer version,
            @RequestParam String serviceName
    ) {
        return mapper.toResponse(
                service.resolve(problemId, version, serviceName)
        );
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

