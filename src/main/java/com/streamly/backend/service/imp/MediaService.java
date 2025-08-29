package com.streamly.backend.service.imp;


import com.streamly.backend.entity.Album;
import com.streamly.backend.entity.MediaFile;
import com.streamly.backend.entity.MediaFileType;
import com.streamly.backend.entity.User;
import com.streamly.backend.exceptions.FileStorageException;
import com.streamly.backend.exceptions.MaliciousFileException;
import com.streamly.backend.exceptions.ResourceNotFoundException;
import com.streamly.backend.repository.AlbumRepository;
import com.streamly.backend.repository.MediaFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class MediaService {

    private final MediaFileRepository mediaFileRepository;
    private final MediaStorageService mediaStorageService;
    private final MediaSecurityService mediaSecurityService;
    private final AlbumRepository albumRepository;


    public MediaFile uploadMedia(MultipartFile file, User user, Long albumId) {
        Optional<Album> albumOpt = albumRepository.findById(albumId);
        if(albumOpt.isEmpty()){
            throw new ResourceNotFoundException("Album", "id", albumId);
        }

        if (!mediaSecurityService.isFileSafe(file)) {
            throw new MaliciousFileException("File appears to be malicious");
        }

        MediaFileType fileType = mediaSecurityService.detectMediaType(file);

        String storedPath = mediaStorageService.storeFile(file, fileType);


        String originalName = file.getOriginalFilename();
        if (originalName == null) {
            originalName = "unknown_file";
        }

        if (storedPath == null || storedPath.trim().isEmpty()) {
            throw new FileStorageException("Failed to store file: stored path is empty");
        }

        MediaFile mediaFile = new MediaFile();
        mediaFile.setOriginalName(originalName);
        mediaFile.setStoredPath(storedPath);
        mediaFile.setMediaFileType(fileType);
        mediaFile.setSizeInMB((float) file.getSize() / (1024 * 1024));
        mediaFile.setUploadedBy(user);
        mediaFile.setAlbum(albumOpt.get());
        mediaFile.setDownloadCount(0L);
        mediaFile.setViewsCount(0L);


        return mediaFileRepository.save(mediaFile);
    }


    @Transactional
    public List<MediaFile> addMultipleMediaToAlbum(Long albumId, List<Long> mediaIds, Long userId) {
        Album album = albumRepository.findById(albumId).orElseThrow(() -> new ResourceNotFoundException("Album", "id", albumId));

        if (!album.getCreatedBy().getId().equals(userId)) {
            throw new AccessDeniedException("You can only add media to your own albums");
        }

        List<MediaFile> mediaFiles = new ArrayList<>();

        for (Long mediaId : mediaIds) {
            MediaFile mediaFile = getMediaById(mediaId);

            if (!mediaFile.getUploadedBy().getId().equals(userId)) {
                throw new AccessDeniedException("You can only use your own media files");
            }

            mediaFile.setAlbum(album);
            album.addMediaFile(mediaFile);
            mediaFiles.add(mediaFile);
        }

        albumRepository.save(album);
        mediaFileRepository.saveAll(mediaFiles);

        return mediaFiles;
    }


    @Transactional
    public MediaFile removeMediaFromAlbum(Long mediaId, Long userId) {
        MediaFile mediaFile = getMediaById(mediaId);

        if (!mediaFile.getUploadedBy().getId().equals(userId)) {
            throw new AccessDeniedException("You can only modify your own media files");
        }

        mediaFile.setAlbum(null);
        return mediaFileRepository.save(mediaFile);
    }

    @Transactional
    public void deleteMedia(Long id, Long userId) {
        MediaFile mediaFile = getMediaById(id);

        if (!mediaFile.getUploadedBy().getId().equals(userId)) {
            throw new AccessDeniedException("You can only delete your own media files");
        }

        try {
            mediaStorageService.deleteFile(mediaFile.getStoredPath());

            mediaFileRepository.delete(mediaFile);
        } catch (FileStorageException ex) {
            throw new FileStorageException("Failed to delete media file: " + ex.getMessage());
        }
    }

    public MediaFile getMediaById(Long id) {
        return mediaFileRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Media file", "id", id));
    }
}