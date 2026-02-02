package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.Option;
import com.englishskillstudio.dto.test.OptionDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OptionMapper {
    OptionDto toDto(Option option);
}
