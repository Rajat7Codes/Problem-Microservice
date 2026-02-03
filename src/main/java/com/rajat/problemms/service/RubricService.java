package com.rajat.problemms.service;

import com.rajat.problemms.dto.RubricRequest;
import com.rajat.problemms.model.Rubric;
import com.rajat.problemms.repository.RubricRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.rajat.problemms.validation.Validator.validateWeights;

@Service
public class RubricService {

    private final RubricRepository rubricRepository;

    public RubricService(RubricRepository rubricRepository) {
        this.rubricRepository = rubricRepository;
    }

    public Rubric create(Rubric rubric) {
        validateWeights(rubric.getDimensions());
        return rubricRepository.save(rubric);
    }

    public Rubric update(String id, RubricRequest request) {
        Rubric existing = rubricRepository.findById(id).orElseThrow();
        existing.updateFrom(request);
        validateWeights(existing.getDimensions());
        return rubricRepository.save(existing);
    }

    public List<Rubric> getAll() {
        return rubricRepository.findAll();
    }
}
