package com.streamly.backend.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TagDTO {
    private Long id;
    @Size(min = 3, max = 50, message = "Tag name must be between 3 and 50 characters")
    private String name;
}
