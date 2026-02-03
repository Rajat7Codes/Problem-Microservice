package com.rajat.problemms.dto.ai;


public record AIResponse(
        boolean successful,
        String content,
        String error
) { }

