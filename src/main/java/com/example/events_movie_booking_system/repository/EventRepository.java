package com.example.events_movie_booking_system.repository;
import java.util.List;
import com.example.events_movie_booking_system.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByOrganizerId(Long organizerId);
    List<Event> findByApprovedTrue();
    List<Event> findByApprovedFalse();
    

}
