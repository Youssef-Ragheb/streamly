package com.streamly.backend.service.imp;

import com.streamly.backend.dto.UserDTO;
import com.streamly.backend.dto.request.LoginRequest;
import com.streamly.backend.dto.request.SignupRequest;
import com.streamly.backend.dto.response.AuthResponse;
import com.streamly.backend.exceptions.InvalidCredentialsException;
import com.streamly.backend.secuirty.JwtUtil;
import com.streamly.backend.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImp implements AuthService {
    private final UserServiceImp userServiceImp;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil tokenProvider;

    CustomUserDetailsServiceImp customUserDetailsServiceImp;

    public AuthResponse login(LoginRequest request) throws InvalidCredentialsException {
        UserDetails userDetails = customUserDetailsServiceImp.loadUserByUsername(request.getEmail());

        if (!passwordEncoder.matches(request.getPassword(), userDetails.getPassword())) {
            throw new InvalidCredentialsException("Invalid Password");
        }

        return new AuthResponse(tokenProvider.generateToken(userDetails));
    }

    public AuthResponse register(SignupRequest signupRequest) {
        UserDTO userDTO = userServiceImp.createUser(signupRequest);

        UserDetails userDetails = customUserDetailsServiceImp.loadUserByUsername(userDTO.getEmail());
        return new AuthResponse(tokenProvider.generateToken(userDetails));
    }
}
