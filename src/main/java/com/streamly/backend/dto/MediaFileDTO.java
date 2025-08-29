package com.streamly.backend.dto;

import com.streamly.backend.entity.MediaFileType;
import lombok.Data;

import java.sql.Timestamp;
import java.time.Instant;

@Data
public class MediaFileDTO {
    private Long id;
    private Long albumId;
    private String originalName;
    private String mediaFilePath;
    private MediaFileType mediaFileType;
    private float sizeInMB;
    private Instant uploadedAt;
    private Long viewsCount;
    private Long downloadCount;
}
