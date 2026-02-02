package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.Part;
import com.englishskillstudio.dto.test.PartDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {QuestionMapper.class})
public interface PartMapper {
    PartDto toDto(Part part);
}
