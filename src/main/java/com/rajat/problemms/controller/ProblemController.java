package com.rajat.problemms.controller;

import com.rajat.problemms.dto.ProblemRequest;
import com.rajat.problemms.dto.ProblemResponse;
import com.rajat.problemms.dto.mapper.ProblemMapper;
import com.rajat.problemms.service.ProblemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@CrossOrigin
public class ProblemController {
    private final ProblemService problemService;
    private final ProblemMapper problemMapper;

    public ProblemController(ProblemService problemService, ProblemMapper problemMapper) {
        this.problemService = problemService;
        this.problemMapper = problemMapper;
    }

    @PostMapping
    public ProblemResponse create(@RequestBody ProblemRequest request) {
        return problemMapper.toResponse(problemService.create(problemMapper.toEntity(request)));
    }

    @GetMapping
    public List<ProblemResponse> getActiveProblems() {
        return problemService.getActiveProblems().stream().map(problemMapper::toResponse).toList();
    }

    @GetMapping("/{id}/versions/{version}")
    public ProblemResponse getProblem(@PathVariable String id, @PathVariable Integer version) {
        return problemMapper.toResponse(problemService.get(id, version));
    }
}

