package com.example.events_movie_booking_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // MANY bookings -> ONE user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // MANY bookings -> ONE event
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    private Integer quantity;

    private Double totalPrice;

    private LocalDateTime bookingTime;
}
