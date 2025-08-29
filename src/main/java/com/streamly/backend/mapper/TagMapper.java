package com.streamly.backend.mapper;

import com.streamly.backend.dto.TagDTO;
import com.streamly.backend.entity.Tag;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagDTO toDto(Tag tag);

    List<TagDTO> toDtoList(List<Tag> tags);
    List<Tag> toEntityList(List<TagDTO> tagDTOs);
    Tag toEntity(TagDTO tagDTO);
}
