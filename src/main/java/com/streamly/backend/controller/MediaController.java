package com.streamly.backend.controller;

import com.streamly.backend.dto.request.AddMultipleMediaToAlbumRequest;
import com.streamly.backend.dto.response.UploadMediaResponse;
import com.streamly.backend.entity.MediaFile;
import com.streamly.backend.secuirty.UserDetailsAdapter;
import com.streamly.backend.service.imp.MediaService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @PostMapping("/upload")
    public ResponseEntity<UploadMediaResponse> uploadMedia(
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal UserDetailsAdapter userDetails,@PathParam("albumId") Long albumId) {


        MediaFile mediaFile = mediaService.uploadMedia(file, userDetails.getUser(), albumId);

        UploadMediaResponse response = new UploadMediaResponse();
        response.setMediaId(mediaFile.getId());
        response.setOriginalName(mediaFile.getOriginalName());
        response.setMediaFileType(mediaFile.getMediaFileType());
        response.setSizeInMB(mediaFile.getSizeInMB());
        response.setPublicUrl("/api/media/" + mediaFile.getId());
        response.setAlbumId(albumId);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/add-to-album")
    public ResponseEntity<List<MediaFile>> addMediaToAlbum(
            @Valid @RequestBody AddMultipleMediaToAlbumRequest request,
            @AuthenticationPrincipal UserDetailsAdapter userDetails) {

        List<MediaFile> mediaFiles = mediaService.addMultipleMediaToAlbum(
                request.getAlbumId(),
                request.getMediaIds(),
                userDetails.getUser().getId()
        );

        return ResponseEntity.ok(mediaFiles);
    }

    @DeleteMapping("/{id}/remove-from-album")
    public ResponseEntity<MediaFile> removeMediaFromAlbum(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetailsAdapter userDetails) {

        MediaFile mediaFile = mediaService.removeMediaFromAlbum(id, userDetails.getUser().getId());
        return ResponseEntity.ok(mediaFile);
    }
}
