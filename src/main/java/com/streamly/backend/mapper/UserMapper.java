package com.streamly.backend.mapper;

import com.streamly.backend.dto.UserDTO;
import com.streamly.backend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target = "albums", ignore = true)
    @Mapping(target = "mediaViews", ignore = true)
    @Mapping(target = "mediaDownloads", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDTO userDTO);

    UserDTO toDto(User user);
}
