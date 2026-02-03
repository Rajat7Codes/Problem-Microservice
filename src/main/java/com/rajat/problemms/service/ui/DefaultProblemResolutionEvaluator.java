package com.rajat.problemms.service.ui;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajat.problemms.dto.ResolutionResult;
import com.rajat.problemms.dto.ui.UIInputSnapshot;
import com.rajat.problemms.model.Problem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@SuppressWarnings("unchecked")
@Service
public class DefaultProblemResolutionEvaluator
        implements ProblemResolutionEvaluator {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public ResolutionResult evaluate(Problem problem, UIInputSnapshot snapshot) {
        Map<String, Object> criteria = parse(problem.getSuccessCriteria());
        List<String> unmet = new ArrayList<>();

        // Primary CTA enforcement
        if (Boolean.TRUE.equals(criteria.get("primary_cta_required"))) {
            if (!snapshot.visualHierarchy().hasClearPrimaryCTA()) {
                unmet.add("Primary call-to-action is required but not detected");
            }
        }

        // Trust enforcement
        if (Boolean.TRUE.equals(criteria.get("trust_signals_required"))) {
            if (!snapshot.trust().hasAnySignals()) {
                unmet.add("Trust signals are required but not present");
            }
        }

        return new ResolutionResult(
                unmet.isEmpty(),
                unmet
        );
    }

    private Map<String, Object> parse(String json) {
        try {
            return mapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Invalid successCriteria JSON", e
            );
        }
    }
}

