package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.Test;
import com.englishskillstudio.dto.test.TestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestMapper {
    
    @Mapping(target = "createdByName", source = "createdBy.fullName")
    @Mapping(target = "totalParts", expression = "java(test.getParts() != null ? test.getParts().size() : 0)")
    @Mapping(target = "totalQuestions", expression = "java(calculateTotalQuestions(test))")
    TestDto toDto(Test test);
    
    default Integer calculateTotalQuestions(Test test) {
        if (test.getParts() == null) return 0;
        return test.getParts().stream()
                .mapToInt(part -> part.getQuestions() != null ? part.getQuestions().size() : 0)
                .sum();
    }
}
