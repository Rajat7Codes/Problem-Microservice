package com.rajat.problemms.service.ui;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajat.problemms.dto.ui.EvaluationContext;
import com.rajat.problemms.dto.ui.ProblemContext;
import com.rajat.problemms.dto.ui.RubricContext;
import com.rajat.problemms.dto.ui.UIInputSnapshot;
import com.rajat.problemms.model.Problem;
import com.rajat.problemms.model.Rubric;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@SuppressWarnings({"unchecked"})
@Service
public class DefaultEvaluationContextBuilder implements EvaluationContextBuilder {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public EvaluationContext build(Problem problem, Rubric rubric, UIInputSnapshot snapshot) {
        return new EvaluationContext(
                buildProblemContext(problem),
                buildRubricContext(rubric),
                snapshot
        );
    }

    private ProblemContext buildProblemContext(Problem problem) {
        return new ProblemContext(
                problem.getKey().getId(),
                problem.getKey().getVersion(),
                problem.getTitle(),
                problem.getIntent(),
                parseJson(problem.getContext()),
                parseList(problem.getEvaluationFocus())
        );
    }

    private RubricContext buildRubricContext(Rubric rubric) {
        if(rubric == null) return null;
        return new RubricContext(
                rubric.getId(),
                rubric.getService(),
                parseWeights(rubric.getDimensions()),
                rubric.getScoreMin(),
                rubric.getScoreMax()
        );
    }

    private Map<String, Object> parseJson(String json) {
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid JSON in problem context", e);
        }
    }

    private List<String> parseList(String json) {
        try {
            return objectMapper.readValue(json, List.class);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid evaluation focus", e);
        }
    }

    private Map<String, Double> parseWeights(String json) {
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new IllegalStateException("Invalid rubric dimensions", e);
        }
    }
}
