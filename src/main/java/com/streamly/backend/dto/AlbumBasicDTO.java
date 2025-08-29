package com.streamly.backend.dto;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class AlbumBasicDTO {
    private Long id;
    private String title;
    private String description;
    private String thumbnailUrl;
    private Instant createdAt;
    private List<Long> mediaFiles;
    private List<Long> tags;
}
