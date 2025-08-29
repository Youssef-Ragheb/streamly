package com.streamly.backend.dto.request;

import com.streamly.backend.entity.Role;
import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class SignupRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    @Pattern(regexp = "^[\\p{L} .'-]+$", message = "Name can only contain letters, spaces, dots, apostrophes and hyphens")
    private String name;

    @NotBlank
    @Size(min = 8, max = 100, message = "Password must be between 8 and 100 characters")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).*$",
            message = "Password must contain at least one digit, one lowercase and one uppercase letter")
    private String password;
    private Role role;
}
