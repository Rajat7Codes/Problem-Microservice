package com.rajat.problemms.service;

import com.rajat.problemms.dto.EvaluationProfileRequest;
import com.rajat.problemms.model.EvaluationProfile;
import com.rajat.problemms.model.ProblemKey;
import com.rajat.problemms.model.Rubric;
import com.rajat.problemms.repository.EvaluationProfileRepository;
import com.rajat.problemms.repository.ProblemRepository;
import com.rajat.problemms.repository.RubricRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class EvaluationProfileService {
    private final EvaluationProfileRepository evaluationProfileRepository;
    private final ProblemRepository problemRepository;
    private final RubricRepository rubricRepository;

    public EvaluationProfileService(EvaluationProfileRepository evaluationProfileRepository, ProblemRepository problemRepository, RubricRepository rubricRepository) {
        this.evaluationProfileRepository = evaluationProfileRepository;
        this.problemRepository = problemRepository;
        this.rubricRepository = rubricRepository;
    }

    public EvaluationProfile create(EvaluationProfileRequest request) {
        ProblemKey problemKey = new ProblemKey(request.problemId(), request.problemVersion());
        if (!problemRepository.existsById(problemKey)) {
            throw new IllegalStateException("Problem not found: " + request.problemId() + " v" + request.problemVersion());
        }

        Rubric rubric = rubricRepository.findById(request.rubricId()).orElseThrow(() -> new IllegalStateException("Rubric not found: " + request.rubricId()));
        if (!rubric.getService().equals(request.service())) {
            throw new IllegalStateException("Rubric service mismatch. Expected: " + request.service() + ", Found: " + rubric.getService());
        }

        boolean evaluationProfileExists = evaluationProfileRepository.findByProblemIdAndProblemVersionAndService(request.problemId(), request.problemVersion(), request.service()).isPresent();
        if (evaluationProfileExists) {
            throw new IllegalStateException("Binding already exists for problem " + request.problemId() + " v" + request.problemVersion() + " and service " + request.service());
        }

        EvaluationProfile binding = new EvaluationProfile();
        binding.setProblemId(request.problemId());
        binding.setProblemVersion(request.problemVersion());
        binding.setService(request.service());
        binding.setRubricId(request.rubricId());
        return evaluationProfileRepository.save(binding);
    }

    @Transactional(readOnly = true)
    public EvaluationProfile resolve(String problemId, Integer problemVersion, String service) {
        return evaluationProfileRepository.findByProblemIdAndProblemVersionAndService(problemId, problemVersion, service).orElseThrow(() -> new IllegalStateException("No binding found for problem " + problemId + " v" + problemVersion + " and service " + service));
    }

    @Transactional(readOnly = true)
    public List<EvaluationProfile> getAll() {
        return evaluationProfileRepository.findAll();
    }

    public void delete(UUID id) {
        if (!evaluationProfileRepository.existsById(id)) {
            throw new IllegalStateException("Binding not found: " + id);
        }
        evaluationProfileRepository.deleteById(id);
    }
}

