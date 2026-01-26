package com.example.events_movie_booking_system.service;

import com.example.events_movie_booking_system.dto.BookingRequestDTO;
import com.example.events_movie_booking_system.dto.BookingResponseDTO;
import com.example.events_movie_booking_system.entity.Booking;
import com.example.events_movie_booking_system.entity.Event;
import com.example.events_movie_booking_system.entity.User;
import com.example.events_movie_booking_system.repository.BookingRepository;
import com.example.events_movie_booking_system.repository.EventRepository;
import com.example.events_movie_booking_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public BookingResponseDTO createBooking(BookingRequestDTO request) {

    String email = SecurityContextHolder
            .getContext()
            .getAuthentication()
            .getName();

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Event event = eventRepository.findById(request.getEventId())
            .orElseThrow(() -> new RuntimeException("Event not found"));

    Booking booking = new Booking();
    booking.setUser(user);
    booking.setEvent(event);

    bookingRepository.save(booking);

    return new BookingResponseDTO(
                booking.getId(),
        booking.getEvent().getTitle(),
        booking.getQuantity(),
        booking.getTotalPrice(),
        booking.getBookingTime()
    );
}


    public List<BookingResponseDTO> getBookingsByUser(Long userId) {

    return bookingRepository.findByUserId(userId)
            .stream()
            .map(booking -> new BookingResponseDTO(
                    booking.getId(),
                    booking.getEvent().getTitle(),
                    booking.getQuantity(),
                    booking.getTotalPrice(),
                    booking.getBookingTime()
            ))
            .collect(Collectors.toList());
}
}
