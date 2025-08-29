package com.streamly.backend.service.imp;

import com.streamly.backend.entity.MediaFileType;
import com.streamly.backend.exceptions.FileStorageException;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
@Slf4j
public class MediaStorageService {

    @Value("${media.upload-dir:./uploads}")
    private String uploadDir;


    @PostConstruct
    public void init() {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            for (MediaFileType type : MediaFileType.values()) {
                Path typePath = uploadPath.resolve(type.toString().toLowerCase());
                if (!Files.exists(typePath)) {
                    Files.createDirectories(typePath);
                }
            }
        } catch (IOException ex) {
            throw new FileStorageException("Could not initialize storage", ex);
        }
    }

    public String storeFile(MultipartFile file, MediaFileType fileType) throws FileStorageException {
        try {
            Path uploadPath = Paths.get(uploadDir, fileType.toString().toLowerCase());

            String fileName = generateUniqueFileName(file.getOriginalFilename());
            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            log.info("File stored successfully: {}", filePath);
            return filePath.toString();

        } catch (IOException ex) {
            log.error("Failed to store file: {}", file.getOriginalFilename(), ex);
            throw new FileStorageException("Failed to store file: " + file.getOriginalFilename(), ex);
        }
    }

    private String generateUniqueFileName(String originalFileName) {
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        return UUID.randomUUID() + extension;
    }

    public void deleteFile(String filePath) throws FileStorageException {
        try {
            if (filePath == null || filePath.trim().isEmpty()) {
                log.warn("Attempted to delete file with empty path");
                return;
            }

            Path path = Paths.get(filePath);
            if (Files.exists(path)) {
                Files.delete(path);
                log.info("File deleted successfully: {}", filePath);
            } else {
                log.warn("File not found for deletion: {}", filePath);
            }
        } catch (IOException ex) {
            log.error("Failed to delete file: {}", filePath, ex);
            throw new FileStorageException("Failed to delete file: " + filePath, ex);
        } catch (InvalidPathException ex) {
            log.error("Invalid file path: {}", filePath, ex);
            throw new FileStorageException("Invalid file path: " + filePath, ex);
        }
    }
}