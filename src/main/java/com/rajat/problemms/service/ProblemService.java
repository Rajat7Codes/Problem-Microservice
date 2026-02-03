package com.rajat.problemms.service;

import com.rajat.problemms.model.Problem;
import com.rajat.problemms.model.ProblemKey;
import com.rajat.problemms.repository.ProblemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProblemService {
    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    public Problem create(Problem problem) {
        if (problemRepository.existsById(problem.getKey())) {
            throw new IllegalStateException("Problem version already exists");
        }
        return problemRepository.save(problem);
    }

    public List<Problem> getActiveProblems() {
        return problemRepository.findByStatus("ACTIVE");
    }

    public Problem get(String id, Integer version) {
        return problemRepository.findById(new ProblemKey(id, version)).orElseThrow();
    }
}

