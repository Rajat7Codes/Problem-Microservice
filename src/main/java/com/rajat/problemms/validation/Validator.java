package com.rajat.problemms.validation;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class Validator {
    private static final double WEIGHT_SUM = 1.0;
    private static final double ALLOWED_WEIGHT_ERROR = 0.0001;
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final TypeReference<Map<String, Double>> weightJsonType =
            new TypeReference<>() {
            };

    public static void validateWeights(String dimensionsJson) {
        Map<String, Double> weights = parseWeights(dimensionsJson);
        double totalWeight = calculateTotalWeight(weights);

        if (!isApproximatelyEqual(totalWeight)) {
            throw new IllegalArgumentException("Rubric weights must sum to 1.0, but found: " + totalWeight);
        }
    }

    private static double calculateTotalWeight(Map<String, Double> weights) {
        return weights.values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }

    private static Map<String, Double> parseWeights(String json) {
        try {
            return OBJECT_MAPPER.readValue(json, weightJsonType);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Rubric dimensions must be valid JSON object of <String, Double>", e);
        }
    }

    private static boolean isApproximatelyEqual(double a) {
        return Math.abs(a - Validator.WEIGHT_SUM) < ALLOWED_WEIGHT_ERROR;
    }
}
