package com.streamly.backend.service;

import com.streamly.backend.dto.AlbumBasicDTO;
import com.streamly.backend.dto.AlbumDetailsDTO;
import com.streamly.backend.dto.request.CreateAlbumRequest;
import com.streamly.backend.dto.response.PaginatedResponse;
import com.streamly.backend.secuirty.UserDetailsAdapter;

import java.time.Instant;

public interface AlbumService {

    void deleteAlbum(Long id);
    AlbumBasicDTO updateAlbum(Long id, CreateAlbumRequest albumRequest);
    PaginatedResponse<AlbumBasicDTO> getAlbums(Instant cursor, int size);
    PaginatedResponse<AlbumBasicDTO> searchAlbums(String title, Instant cursor, int size);
    AlbumDetailsDTO getAlbumById(Long id);
    AlbumBasicDTO createAlbum(CreateAlbumRequest albumRequest, UserDetailsAdapter userDetails);

}
