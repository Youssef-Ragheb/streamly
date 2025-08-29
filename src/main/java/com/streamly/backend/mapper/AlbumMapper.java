package com.streamly.backend.mapper;


import com.streamly.backend.dto.AlbumBasicDTO;
import com.streamly.backend.dto.AlbumDetailsDTO;
import com.streamly.backend.dto.request.CreateAlbumRequest;
import com.streamly.backend.entity.Album;
import com.streamly.backend.entity.MediaFile;
import com.streamly.backend.entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {MediaFileMapper.class, TagMapper.class})
public interface AlbumMapper {
    AlbumMapper INSTANCE = Mappers.getMapper(AlbumMapper.class);

    @Mapping(target = "mediaFiles", source = "mediaFiles")
    @Mapping(target = "tags", source = "tags")
    AlbumDetailsDTO toDetailsDto(Album album);

    @Mapping(target = "mediaFiles", source = "mediaFiles", qualifiedByName = "mapMediaFilesToIds")
    @Mapping(target = "tags", source = "tags", qualifiedByName = "mapTagsToIds")
    AlbumBasicDTO toBasicDto(Album album);

    @Named("mapMediaFilesToIds")
    default List<Long> mapMediaFilesToIds(List<MediaFile> mediaFiles) {
        if (mediaFiles == null) return Collections.emptyList();
        return mediaFiles.stream().map(MediaFile::getId).collect(Collectors.toList());
    }

    @Named("mapTagsToIds")
    default List<Long> mapTagsToIds(List<Tag> tags) {
        if (tags == null) return Collections.emptyList();
        return tags.stream().map(Tag::getId).collect(Collectors.toList());
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "mediaFiles", ignore = true)
    @Mapping(target = "tags", ignore = true)
    Album toEntity(CreateAlbumRequest request);
}