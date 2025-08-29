package com.streamly.backend.service.imp;

import com.streamly.backend.entity.User;
import com.streamly.backend.exceptions.InvalidCredentialsException;
import com.streamly.backend.repository.UserRepository;
import com.streamly.backend.secuirty.UserDetailsAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsServiceImp implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws InvalidCredentialsException {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new InvalidCredentialsException());

        return UserDetailsAdapter.from(user);
    }

}