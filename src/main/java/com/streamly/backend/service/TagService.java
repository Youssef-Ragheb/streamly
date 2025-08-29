package com.streamly.backend.service;

import com.streamly.backend.dto.TagDTO;

import java.util.List;

public interface TagService {
    List<TagDTO> getTagsByIds(List<Long> tagIds);
    List<TagDTO> getAllTags();
    TagDTO updateTag(Long id, TagDTO tagDTO);
    TagDTO getTagById(Long id);
    TagDTO createTag(TagDTO tagDTO);

}
