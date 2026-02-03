package com.rajat.problemms.dto.mapper;

import com.rajat.problemms.dto.RubricRequest;
import com.rajat.problemms.dto.RubricResponse;
import com.rajat.problemms.model.Rubric;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RubricMapper {
    RubricResponse toResponse(Rubric rubric);
    Rubric toEntity(RubricRequest request);
}

