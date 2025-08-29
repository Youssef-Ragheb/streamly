package com.streamly.backend.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class AddMultipleMediaToAlbumRequest {
    @NotNull(message = "Album ID is required")
    private Long albumId;

    @NotEmpty(message = "At least one media ID is required")
    private List<@Positive(message = "Media ID must be positive") Long> mediaIds;
}