package com.streamly.backend.service.imp;

import com.streamly.backend.dto.UserDTO;
import com.streamly.backend.dto.request.SignupRequest;
import com.streamly.backend.entity.User;
import com.streamly.backend.exceptions.ConflictException;
import com.streamly.backend.mapper.UserMapper;
import com.streamly.backend.repository.UserRepository;
import com.streamly.backend.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    public UserDTO createUser(SignupRequest signupRequest) {
        if (findByEmail(signupRequest.getEmail()).isPresent()) {
            throw new ConflictException("User", "email", signupRequest.getEmail());
        }

        User user = new User();
        user.setEmail(signupRequest.getEmail());
        user.setName(signupRequest.getName());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setRole(signupRequest.getRole());

        return userMapper.toDto(userRepository.save(user));
    }

}
