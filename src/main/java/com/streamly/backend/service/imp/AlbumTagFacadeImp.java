package com.streamly.backend.service.imp;

import com.streamly.backend.entity.Album;
import com.streamly.backend.entity.Tag;
import com.streamly.backend.exceptions.ResourceNotFoundException;
import com.streamly.backend.repository.AlbumRepository;
import com.streamly.backend.repository.TagRepository;
import com.streamly.backend.service.AlbumTagFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlbumTagFacadeImp implements AlbumTagFacade {
    private final AlbumRepository albumRepository;
    private final TagRepository tagRepository;

    @Transactional
    public void deleteTag(Long tagId) {
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new ResourceNotFoundException("Tag not found with id: " , tagId));

        removeTagFromAllAlbums(tagId);

        tagRepository.delete(tag);
    }

    @Transactional
    public void removeTagFromAllAlbums(Long tagId) {
        List<Album> albums = albumRepository.findByTagsId(tagId);

        albums.forEach(album -> {
            album.getTags().removeIf(tag -> tag.getId().equals(tagId));
            albumRepository.save(album);
        });
    }

}