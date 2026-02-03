package com.rajat.problemms.controller;

import com.rajat.problemms.dto.RubricRequest;
import com.rajat.problemms.dto.RubricResponse;
import com.rajat.problemms.dto.mapper.RubricMapper;
import com.rajat.problemms.service.RubricService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rubrics")
public class RubricController {
    private final RubricService rubricService;
    private final RubricMapper rubricMapper;

    public RubricController(RubricService rubricService, RubricMapper rubricMapper) {
        this.rubricService = rubricService;
        this.rubricMapper = rubricMapper;
    }

    @PostMapping
    public RubricResponse create(@RequestBody RubricRequest request) {
        return rubricMapper.toResponse(
                rubricService.create(rubricMapper.toEntity(request))
        );
    }

    @PutMapping("/{id}")
    public RubricResponse update(@PathVariable String id, @RequestBody RubricRequest request) {
        return rubricMapper.toResponse(rubricService.update(id, request));
    }

    @GetMapping
    public List<RubricResponse> getAll() {
        return rubricService.getAll().stream()
                .map(rubricMapper::toResponse)
                .toList();
    }
}

