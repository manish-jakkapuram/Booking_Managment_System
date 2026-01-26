package com.example.events_movie_booking_system.controller;

import com.example.events_movie_booking_system.dto.EventResponseDTO;
import com.example.events_movie_booking_system.entity.Event;
import com.example.events_movie_booking_system.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // CREATE EVENT
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    // GET ALL EVENTS (PUBLIC BROWSE)
  @GetMapping
public List<EventResponseDTO> getAllEvents() {
    return eventService.getAllEvents();
}

    // GET EVENT BY ID
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    // DELETE EVENT (ADMIN / ORGANIZER later)
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }

    @GetMapping("/organizer/{organizerId}")
public List<EventResponseDTO> getEventsByOrganizer(@PathVariable Long organizerId) {
    return eventService.getEventsByOrganizer(organizerId);
}
@GetMapping("/public")
public List<EventResponseDTO> getPublicEvents() {
    return eventService.getApprovedEvents();
}

@GetMapping("/admin/pending")
public List<EventResponseDTO> getPendingEvents() {
    return eventService.getPendingEvents();
}

@PutMapping("/admin/approve/{eventId}")
public String approveEvent(@PathVariable Long eventId) {
    eventService.approveEvent(eventId);
    return "Event approved successfully";
}

}
