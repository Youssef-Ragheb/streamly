package com.streamly.backend.dto.response;

import com.streamly.backend.entity.MediaFileType;
import lombok.Data;

@Data
public class UploadMediaResponse {
    private Long mediaId;
    private String originalName;
    private MediaFileType mediaFileType;
    private Float sizeInMB;
    private String publicUrl;
    private Long albumId;
}