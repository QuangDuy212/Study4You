package com.englishskillstudio.mapper;

import com.englishskillstudio.domain.User;
import com.englishskillstudio.dto.auth.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserDto toDto(User user);
}
