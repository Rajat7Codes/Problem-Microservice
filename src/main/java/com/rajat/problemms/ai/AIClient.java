package com.rajat.problemms.ai;

import com.rajat.problemms.dto.ai.AIRequest;
import com.rajat.problemms.dto.ai.AIResponse;

public interface AIClient {
    AIResponse execute(AIRequest request);
}

