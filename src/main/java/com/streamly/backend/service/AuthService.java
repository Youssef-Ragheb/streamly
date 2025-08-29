package com.streamly.backend.service;

import com.streamly.backend.dto.request.LoginRequest;
import com.streamly.backend.dto.request.SignupRequest;
import com.streamly.backend.dto.response.AuthResponse;
import com.streamly.backend.exceptions.InvalidCredentialsException;
import jakarta.security.auth.message.AuthException;

public interface AuthService {
    AuthResponse register(SignupRequest signupRequest) throws AuthException;
    AuthResponse login(LoginRequest request) throws InvalidCredentialsException;
}
