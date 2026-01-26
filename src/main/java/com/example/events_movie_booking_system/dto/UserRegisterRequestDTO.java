package com.example.events_movie_booking_system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterRequestDTO {

    private String name;
    private String email;
    private String password;
    private String role;
}
