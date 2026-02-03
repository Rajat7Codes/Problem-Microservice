package com.rajat.problemms.dto.mapper;

import com.rajat.problemms.dto.ProblemRequest;
import com.rajat.problemms.dto.ProblemResponse;
import com.rajat.problemms.model.Problem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProblemMapper {
    @Mapping(target = "id", source = "key.id")
    @Mapping(target = "version", source = "key.version")
    ProblemResponse toResponse(Problem problem);

    @Mapping(target = "key.id", source = "id")
    @Mapping(target = "key.version", source = "version")
    Problem toEntity(ProblemRequest request);
}


