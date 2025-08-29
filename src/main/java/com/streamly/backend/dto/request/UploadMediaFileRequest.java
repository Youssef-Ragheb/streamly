package com.streamly.backend.dto.request;

import com.streamly.backend.entity.MediaFileType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UploadMediaFileRequest {
    @NotNull(message = "Album ID is required")
    private Long albumId;

    @NotNull(message = "Media file type is required")
    private MediaFileType mediaFileType;

    @NotBlank(message = "Media file path cannot be blank")
    private String mediaFilePath;

    @Positive(message = "File size must be positive")
    @NotNull(message = "File size is required")
    private Float sizeInMB;
}
