package com.example.events_movie_booking_system.controller;

import com.example.events_movie_booking_system.dto.LoginRequestDTO;
import com.example.events_movie_booking_system.dto.LoginResponseDTO;
import com.example.events_movie_booking_system.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {
        return authService.login(request);
    }
}
