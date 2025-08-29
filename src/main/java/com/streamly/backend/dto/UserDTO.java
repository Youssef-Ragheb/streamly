package com.streamly.backend.dto;

import com.streamly.backend.entity.Role;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private String name;
    private Role role;
}
