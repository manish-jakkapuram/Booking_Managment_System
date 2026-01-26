package com.example.events_movie_booking_system.controller;

import com.example.events_movie_booking_system.dto.BookingRequestDTO;
import com.example.events_movie_booking_system.dto.BookingResponseDTO;
import com.example.events_movie_booking_system.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
public BookingResponseDTO bookEvent(
        @RequestBody BookingRequestDTO request
) {
    return bookingService.createBooking(request);
}

    @GetMapping("/user/{userId}")
public List<BookingResponseDTO> getBookingsByUser(@PathVariable Long userId) {
    return bookingService.getBookingsByUser(userId);
}
}
