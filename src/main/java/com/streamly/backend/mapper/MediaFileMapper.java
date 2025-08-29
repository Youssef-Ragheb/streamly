package com.streamly.backend.mapper;

import com.streamly.backend.dto.MediaFileDTO;
import com.streamly.backend.entity.MediaFile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MediaFileMapper {

    @Mapping(target = "albumId", source = "album.id")
    MediaFileDTO toDto(MediaFile mediaFile);

    List<MediaFileDTO> toDtoList(List<MediaFile> mediaFiles);
}
