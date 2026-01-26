package com.example.events_movie_booking_system.service;

import com.example.events_movie_booking_system.dto.UserRegisterRequestDTO;
import com.example.events_movie_booking_system.dto.UserResponseDTO;
import com.example.events_movie_booking_system.entity.Role;
import com.example.events_movie_booking_system.entity.User;
import com.example.events_movie_booking_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponseDTO registerUser(UserRegisterRequestDTO request) {

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // hashing later
        if (request.getRole() != null) {
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));
    } else {
        user.setRole(Role.USER);
    }

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole().name()
        );
    }
}
