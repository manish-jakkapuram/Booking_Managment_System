package com.example.events_movie_booking_system.controller;

import com.example.events_movie_booking_system.dto.EventResponseDTO;
import com.example.events_movie_booking_system.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizer")
@RequiredArgsConstructor
public class OrganizerController {

    private final EventService eventService;

    @GetMapping("/events")
    public List<EventResponseDTO> getMyEvents() {
        return eventService.getMyEvents();
    }
}
