package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.TestAttempt;
import com.englishskillstudio.dto.test.TestAttemptDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TestAttemptMapper {
    
    @Mapping(target = "testId", source = "test.id")
    @Mapping(target = "testTitle", source = "test.title")
    TestAttemptDto toDto(TestAttempt testAttempt);
}
