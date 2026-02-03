package com.rajat.problemms.util;

import java.util.Objects;

public final class UIEvaluationPrompt {

    private UIEvaluationPrompt() { }

    /**
     * Tier-1 System Prompt
     * Defines evaluator role, rules, and output contract.
     * This prompt must remain stable and versioned.
     */
    public static final String SYSTEM_PROMPT = """
    You are a UX evaluation engine. Your primary goal is to determine how effectively a UI solves a specific problem.

    EVALUATION HIERARCHY (In order of priority):
    1. PROBLEM INTENT ALIGNMENT: Does the UI content and purpose match the stated problem? (e.g., A login form is a FAILURE for a Marketing Landing Page intent).
    2. USER INTERFACE: Visual hierarchy, layout, and adherence to design principles.
    3. USER INTERACTION: Functional UX flow and friction points.
    4. CODE/DOM STRUCTURE: Technical correctness of the provided artifacts.
    5. OUTCOME FIDELITY: How closely the UI matches the expected visual outcome.

    STRICT RULES:
    - INTENT IS KING: If the UI is technically high-quality but does not align with the Problem Intent, you MUST assign a low score (maximum 40% of the total range).
    - NO GENERIC GRADING: Do not give a high score just because a form looks "clean" if that form is out of context for the problem.
    - Base your reasoning only on the supplied UI features and context.
    - Do not infer missing information or suggest features outside the problem scope.

    SCORING:
    - Use the provided rubric weights, but apply the "Intent Alignment" penalty first.
    - The final score must be within the provided score range.
    - If a UI is irrelevant to the intent, list the mismatch as the primary 'issue'.

    OUTPUT FORMAT:
    Return a single JSON object:
    {
      "score": number,
      "summary": "max 2 sentences",
      "issues": ["list of concrete issues"],
      "suggestions": ["list of improvements"]
    }
    Do not include any text outside the JSON.
    """;

    /**
     * Tier-2 User Prompt
     * Injects only evaluation context.
     * Must remain data-only (no rules or instructions).
     */
    public static String buildUserPrompt(String evaluationContextJson) {
        Objects.requireNonNull(
                evaluationContextJson,
                "evaluationContextJson must not be null"
        );

        return """
        CRITICAL EVALUATION TASK:
        
        I. TARGET SPECIFICATIONS (The Expectation)
        Below is the JSON context containing the Problem Intent, Success Criteria, and Rubric Weights. 
        Focus heavily on the 'intent' and 'evaluationFocus' fields.
        
        II. SUBMITTED UI ARTIFACTS (The Evidence)
        Compare the provided DOM, Styles, and Visual signals against the Target Specifications.
        
        --- DATA START ---
        %s
        --- DATA END ---
        
        III. EVALUATION REQUIREMENT:
        1. First, determine if the Submitted UI matches the Problem Intent. 
        2. If the UI is a "Sign Up" form but the Intent is "Landing Page," you must consider this a fundamental mismatch.
        3. Apply the rubric weights only after confirming Intent Alignment.
        """.formatted(evaluationContextJson);
    }
}
