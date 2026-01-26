package com.example.events_movie_booking_system.controller;

import com.example.events_movie_booking_system.dto.UserRegisterRequestDTO;
import com.example.events_movie_booking_system.dto.UserResponseDTO;
import com.example.events_movie_booking_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserRegisterRequestDTO request) {
        return userService.registerUser(request);
    }
}
