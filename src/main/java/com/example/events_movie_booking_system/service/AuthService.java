package com.example.events_movie_booking_system.service;

import com.example.events_movie_booking_system.dto.LoginRequestDTO;
import com.example.events_movie_booking_system.dto.LoginResponseDTO;
import com.example.events_movie_booking_system.entity.User;
import com.example.events_movie_booking_system.repository.UserRepository;
import com.example.events_movie_booking_system.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO login(LoginRequestDTO request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return new LoginResponseDTO(token);
    }
}
