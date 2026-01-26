package com.example.events_movie_booking_system.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDTO {

    private Long bookingId;
    private String eventTitle;
    private Integer quantity;
    private Double totalPrice;
    private LocalDateTime bookingTime;
}
