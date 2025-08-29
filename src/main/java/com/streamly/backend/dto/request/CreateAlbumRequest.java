package com.streamly.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

import java.util.List;

@Data
public class CreateAlbumRequest {

    @NotBlank(message = "Title cannot be blank")
    @Size(min = 3, max = 255, message = "Title must be between 3 and 255 characters")
    @Pattern(regexp = "^[\\p{L}\\p{Nd} .,'!&()-]+$", message = "Title contains invalid characters")
    private String title;

    @Size(max = 1024)
    private String description;

    @NotBlank(message = "Thumbnail URL cannot be blank")
    @Size(max = 2048, message = "Thumbnail URL cannot exceed 2048 characters")
    @URL(message = "Thumbnail must be a valid URL")
    private String thumbnailUrl;

    @Size(max = 20, message = "Cannot add more than 20 tags")
    private List<@Positive(message = "Tag ID must be a positive number") Long> tagIds;
}

