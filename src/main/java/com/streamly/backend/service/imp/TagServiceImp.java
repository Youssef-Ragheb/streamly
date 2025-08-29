package com.streamly.backend.service.imp;

import com.streamly.backend.dto.TagDTO;
import com.streamly.backend.entity.Tag;
import com.streamly.backend.exceptions.ConflictException;
import com.streamly.backend.mapper.TagMapper;
import com.streamly.backend.repository.TagRepository;
import com.streamly.backend.service.TagService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TagServiceImp implements TagService {
    private final TagRepository tagRepository;
    private final TagMapper tagMapper;


    public List<TagDTO> getTagsByIds(List<Long> tagIds) {
        return tagMapper.toDtoList(tagRepository.findAllByIdIn(tagIds));
    }

    public List<TagDTO> getAllTags() {
        return tagMapper.toDtoList(tagRepository.findAll());
    }

    public TagDTO createTag(TagDTO tagDTO) {
        if (tagRepository.existsByName(tagDTO.getName())) {
            throw new ConflictException("Tag", "name", tagDTO.getName());
        }
        Tag tag = tagMapper.toEntity(tagDTO);
        Tag savedTag = tagRepository.save(tag);
        return tagMapper.toDto(savedTag);
    }

    public TagDTO updateTag(Long id, TagDTO tagDTO) {
        Tag existingTag = tagRepository.findById(id).orElseThrow(() -> new RuntimeException("Tag not found with id: " + id));
        existingTag.setName(tagDTO.getName());
        Tag updatedTag = tagRepository.save(existingTag);
        return tagMapper.toDto(updatedTag);
    }

    public TagDTO getTagById(Long id) {
        Tag tag = tagRepository.findById(id).orElseThrow(() -> new RuntimeException("Tag not found with id: " + id));
        return tagMapper.toDto(tag);
    }

}
