package com.example.events_movie_booking_system.service;
import com.example.events_movie_booking_system.dto.EventResponseDTO;
import com.example.events_movie_booking_system.entity.Event;
import com.example.events_movie_booking_system.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public Event createEvent(Event event) {
        event.setApproved(false); // admin approval later
        return eventRepository.save(event);
    }

    public List<EventResponseDTO> getAllEvents() {
    return eventRepository.findAll()
            .stream()
            .map(this::mapToDTO)
            .toList();
}


    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public EventResponseDTO mapToDTO(Event event) {
    return new EventResponseDTO(
        event.getId(),
        event.getTitle(),
        event.getDescription(),
        event.getLocation(),
        event.getEventDate(),
        event.getPrice()
    );
}

public List<EventResponseDTO> getEventsByOrganizer(Long organizerId) {

    return eventRepository.findByOrganizerId(organizerId)
            .stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
}
public List<EventResponseDTO> getApprovedEvents() {
    return eventRepository.findByApprovedTrue()
            .stream()
            .map(this::mapToDTO)
            .toList();
}

public List<EventResponseDTO> getPendingEvents() {
    return eventRepository.findByApprovedFalse()
            .stream()
            .map(this::mapToDTO)
            .toList();
}

public void approveEvent(Long eventId) {
    Event event = eventRepository.findById(eventId)
            .orElseThrow(() -> new RuntimeException("Event not found"));

    event.setApproved(true);
    eventRepository.save(event);
}


}
