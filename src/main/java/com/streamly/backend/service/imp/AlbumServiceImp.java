package com.streamly.backend.service.imp;

import com.streamly.backend.dto.AlbumBasicDTO;
import com.streamly.backend.dto.AlbumDetailsDTO;
import com.streamly.backend.dto.TagDTO;
import com.streamly.backend.dto.request.CreateAlbumRequest;
import com.streamly.backend.dto.response.PaginatedResponse;
import com.streamly.backend.entity.Album;
import com.streamly.backend.entity.MediaFile;
import com.streamly.backend.exceptions.ResourceNotFoundException;
import com.streamly.backend.mapper.AlbumMapper;
import com.streamly.backend.mapper.TagMapper;
import com.streamly.backend.repository.AlbumRepository;
import com.streamly.backend.repository.MediaFileRepository;
import com.streamly.backend.secuirty.UserDetailsAdapter;
import com.streamly.backend.service.AlbumService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@AllArgsConstructor
public class AlbumServiceImp implements AlbumService {
    private final AlbumRepository albumRepository;
    private final AlbumMapper albumMapper;
    private final TagServiceImp tagServiceImp;
    private final TagMapper tagMapper;
    private final MediaFileRepository mediaFileRepository;

    @Transactional
    public AlbumBasicDTO createAlbum(CreateAlbumRequest albumRequest, UserDetailsAdapter userDetails) {
        List<TagDTO> tagsDTO = tagServiceImp.getTagsByIds(albumRequest.getTagIds());

        Album album = albumMapper.toEntity(albumRequest);
        album.setCreatedBy(userDetails.getUser());
        album.setTags(tagMapper.toEntityList(tagsDTO));

        Album savedAlbum = albumRepository.save(album);
        return albumMapper.toBasicDto(savedAlbum);
    }

    @Transactional
    public AlbumBasicDTO addMediaToAlbum(Long albumId, List<Long> mediaIds, UserDetailsAdapter userDetails) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new ResourceNotFoundException("Album", "id", albumId));

        if (!album.getCreatedBy().getId().equals(userDetails.getUser().getId())) {
            throw new AccessDeniedException("You can only modify your own albums");
        }

        for (Long mediaId : mediaIds) {
            MediaFile mediaFile = mediaFileRepository.findById(mediaId)
                    .orElseThrow(() -> new ResourceNotFoundException("MediaFile", "id", mediaId));

            if (!mediaFile.getUploadedBy().getId().equals(userDetails.getUser().getId())) {
                throw new AccessDeniedException("You can only use your own media files");
            }

            album.addMediaFile(mediaFile);
        }

        Album updatedAlbum = albumRepository.save(album);
        return albumMapper.toBasicDto(updatedAlbum);
    }

    @Transactional(readOnly = true)
    public AlbumDetailsDTO getAlbumById(Long id) {
        Album album = albumRepository.findById(id).orElseThrow(() -> new RuntimeException("Album not found with id: " + id));
        return albumMapper.toDetailsDto(album);
    }

    @Transactional(readOnly = true)
    public PaginatedResponse<AlbumBasicDTO> searchAlbums(String title, Instant cursor, int size) {

        size = Math.min(Math.max(size, 1), 50);

        List<Album> albums;
        Pageable pageable = PageRequest.of(0, size, Sort.by("createdAt").descending());

        if (cursor == null) {
            albums = albumRepository.findByTitleContainingOrderByCreatedAtDesc(title, pageable);
        } else {
            albums = albumRepository.findByTitleContainingAndCreatedAtBeforeOrderByCreatedAtDesc(title, cursor, pageable);
        }

        boolean hasNext = !albums.isEmpty() && albums.size() == size;
        Instant nextCursor = hasNext ? albums.get(albums.size() - 1).getCreatedAt() : null;

        return new PaginatedResponse<>(albums.stream().map(albumMapper::toBasicDto).toList(), nextCursor, hasNext);
    }

    @Transactional(readOnly = true)
    public PaginatedResponse<AlbumBasicDTO> getAlbums(Instant cursor, int size) {

        size = validatePageSize(size);

        List<Album> albums;
        Pageable pageable = PageRequest.of(0, size, Sort.by("createdAt").descending());

        if (cursor == null) {
            albums = albumRepository.findAllByOrderByCreatedAtDesc(pageable);
        } else {
            albums = albumRepository.findByCreatedAtBeforeOrderByCreatedAtDesc(cursor, pageable);
        }

        boolean hasNext = !albums.isEmpty() && albums.size() == size;
        Instant nextCursor = hasNext ? albums.get(albums.size() - 1).getCreatedAt() : null;

        return new PaginatedResponse<>(albums.stream().map(albumMapper::toBasicDto).toList(), nextCursor, hasNext);
    }


    public AlbumBasicDTO updateAlbum(Long id, CreateAlbumRequest albumRequest) {
        Album existingAlbum = albumRepository.findById(id).orElseThrow(() -> new RuntimeException("Album not found with id: " + id));

        List<TagDTO> tagsDTO = tagServiceImp.getTagsByIds(albumRequest.getTagIds());

        existingAlbum.setTitle(albumRequest.getTitle());
        existingAlbum.setDescription(albumRequest.getDescription());
        existingAlbum.setThumbnailUrl(albumRequest.getThumbnailUrl());
        existingAlbum.setTags(tagMapper.toEntityList(tagsDTO));


        Album updatedAlbum = albumRepository.save(existingAlbum);
        return albumMapper.toBasicDto(updatedAlbum);
    }

    public void deleteAlbum(Long id) {
        Album album = albumRepository.findById(id).orElseThrow(() -> new RuntimeException("Album not found with id: " + id));
        albumRepository.delete(album);
    }

    private int validatePageSize(int size) {
        final int MAX_PAGE_SIZE = 50;
        return Math.min(Math.max(size, 1), MAX_PAGE_SIZE);
    }



}
