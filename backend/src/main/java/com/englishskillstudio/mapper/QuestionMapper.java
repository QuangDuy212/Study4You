package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.Question;
import com.englishskillstudio.dto.test.QuestionDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {OptionMapper.class})
public interface QuestionMapper {
    QuestionDto toDto(Question question);
}
