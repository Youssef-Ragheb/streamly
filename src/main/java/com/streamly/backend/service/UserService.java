package com.streamly.backend.service;

import com.streamly.backend.dto.UserDTO;
import com.streamly.backend.dto.request.SignupRequest;
import com.streamly.backend.entity.User;

import java.util.Optional;

public interface UserService {
    Optional<User> findByEmail(String email);
    UserDTO createUser(SignupRequest signupRequest);

}
