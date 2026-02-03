package com.rajat.problemms.dto.mapper;

import com.rajat.problemms.dto.EvaluationProfileRequest;
import com.rajat.problemms.dto.EvaluationProfileResponse;
import com.rajat.problemms.model.EvaluationProfile;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EvaluationProfileMapper {
    EvaluationProfileResponse toResponse(EvaluationProfile binding);

    EvaluationProfile toEntity(EvaluationProfileRequest request);
}

