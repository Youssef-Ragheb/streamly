package com.streamly.backend.service.imp;

import com.streamly.backend.entity.MediaFileType;
import com.streamly.backend.exceptions.InvalidMediaException;
import com.streamly.backend.exceptions.InvalidMediaTypeException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Service
@Slf4j
public class MediaSecurityService {

    private static final List<String> ALLOWED_IMAGE_TYPES = Arrays.asList("image/jpeg", "image/png", "image/gif", "image/webp");

    private static final List<String> ALLOWED_VIDEO_TYPES = Arrays.asList("video/mp4", "video/quicktime", "video/x-msvideo", "video/webm");

    private static final long MAX_FILE_SIZE = 100 * 1024 * 1024; // 100MB

    public boolean isFileSafe(MultipartFile file) {
        try {
            if (file.isEmpty()) {
                throw new InvalidMediaException("File is empty");
            }


            if (file.getSize() > MAX_FILE_SIZE) {
                throw new InvalidMediaException("File size exceeds maximum allowed size (100MB)");
            }

            String contentType = file.getContentType();
            if (contentType == null || (!ALLOWED_IMAGE_TYPES.contains(contentType) && !ALLOWED_VIDEO_TYPES.contains(contentType))) {
                throw new InvalidMediaTypeException("Unsupported file type: " + contentType);
            }

            if (!isContentTypeMatchesExtension(file)) {
                throw new InvalidMediaException("File extension doesn't match content type");
            }

            return true;
        } catch (InvalidMediaException | InvalidMediaTypeException ex) {
            log.warn("File safety check failed: {}", ex.getMessage());
            throw ex;
        } catch (Exception e) {
            log.warn("Unexpected error during file safety check: {}", e.getMessage());
            throw new InvalidMediaException("Unexpected error during file validation");
        }
    }

    private boolean isContentTypeMatchesExtension(MultipartFile file) {
        String contentType = file.getContentType();
        String originalFilename = file.getOriginalFilename();

        if (contentType == null || originalFilename == null) {
            return false;
        }

        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();

        if (contentType.startsWith("image/")) {
            return Arrays.asList("jpg", "jpeg", "png", "gif", "webp").contains(extension);
        } else if (contentType.startsWith("video/")) {
            return Arrays.asList("mp4", "mov", "avi", "wmv", "webm").contains(extension);
        }

        return false;
    }

    public MediaFileType detectMediaType(MultipartFile file) throws InvalidMediaTypeException {
        String contentType = file.getContentType();
        String originalName = file.getOriginalFilename();

        if (contentType != null) {
            if (contentType.startsWith("image/")) {
                return MediaFileType.IMAGE;
            } else if (contentType.startsWith("video/")) {
                return MediaFileType.VIDEO;
            }
        }

        if (originalName != null) {
            String extension = originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase();
            switch (extension) {
                case "jpg":
                case "jpeg":
                case "png":
                case "gif":
                case "webp":
                    return MediaFileType.IMAGE;
                case "mp4":
                case "mov":
                case "avi":
                case "wmv":
                case "webm":
                    return MediaFileType.VIDEO;
            }
        }

        throw new InvalidMediaTypeException("Unsupported media type: " + originalName);
    }
}