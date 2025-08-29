package com.streamly.backend.controller;

import com.streamly.backend.dto.AlbumBasicDTO;
import com.streamly.backend.dto.AlbumDetailsDTO;
import com.streamly.backend.dto.MediaFileDTO;
import com.streamly.backend.dto.request.CreateAlbumRequest;
import com.streamly.backend.dto.response.PaginatedResponse;
import com.streamly.backend.entity.MediaFile;
import com.streamly.backend.secuirty.UserDetailsAdapter;
import com.streamly.backend.service.imp.AlbumServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/albums")
@AllArgsConstructor
public class AlbumController {

    private final AlbumServiceImp albumServiceImp;

    @PostMapping
    @Secured("ROLE_ADMIN")
    public ResponseEntity<AlbumBasicDTO> createAlbum(
            @RequestBody CreateAlbumRequest albumRequest,
            @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        AlbumBasicDTO createdAlbum = albumServiceImp.createAlbum(albumRequest, userDetails);
        return ResponseEntity.ok(createdAlbum);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumDetailsDTO> getAlbumById(@PathVariable Long id) {
        AlbumDetailsDTO album = albumServiceImp.getAlbumById(id);
        return ResponseEntity.ok(album);
    }

    @GetMapping
    public ResponseEntity<PaginatedResponse<AlbumBasicDTO>> getAlbums(
            @RequestParam(required = false) Instant cursor,
            @RequestParam(defaultValue = "10") int size) {
        PaginatedResponse<AlbumBasicDTO> response = albumServiceImp.getAlbums(cursor, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<PaginatedResponse<AlbumBasicDTO>> searchAlbums(
            @RequestParam String title,
            @RequestParam(required = false) Instant cursor,
            @RequestParam(defaultValue = "10") int size) {
        PaginatedResponse<AlbumBasicDTO> response = albumServiceImp.searchAlbums(title, cursor, size);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<AlbumBasicDTO> updateAlbum(
            @PathVariable Long id,
            @RequestBody CreateAlbumRequest albumRequest) {
        AlbumBasicDTO updatedAlbum = albumServiceImp.updateAlbum(id, albumRequest);
        return ResponseEntity.ok(updatedAlbum);
    }

    @DeleteMapping("/{id}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<Void> deleteAlbum(@PathVariable Long id) {
        albumServiceImp.deleteAlbum(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/media")
    public ResponseEntity<List<MediaFileDTO>> getAlbumMedia(
            @PathVariable Long id) {

        AlbumDetailsDTO album = albumServiceImp.getAlbumById(id);


        return ResponseEntity.ok(album.getMediaFiles());
    }
}
