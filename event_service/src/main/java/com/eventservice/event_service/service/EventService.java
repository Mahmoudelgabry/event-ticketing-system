package com.eventservice.event_service.service;


import com.eventservice.event_service.model.Event;
import com.eventservice.event_service.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(Event event) {
        event.setAvailableSeats(event.getTotalSeats()); // Initially all seats available
        event.setStatus("ACTIVE");
        return eventRepository.save(event);
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository.findByStatus("ACTIVE");
    }

    public void cancelEvent(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        event.setStatus("CANCELED");
        eventRepository.save(event);
    }
    public Event rescheduleEvent(Long id, LocalDate newDate) {
        Event event = eventRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setEventDate(newDate);
        event.setStatus("RESCHEDULED");  // نغير كمان الـ status لو حابب
    return eventRepository.save(event);
    }
    
    public int decreaseAvailableSeats(Long id) {
    Event event = eventRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Event not found"));

    if (event.getAvailableSeats() <= 0) {
        throw new IllegalStateException("No available seats");
    }

    event.setAvailableSeats(event.getAvailableSeats() - 1);
    eventRepository.save(event);

    return event.getAvailableSeats(); // ✅ رجّع العدد بعد الحفظ
    }

    public Integer getAvailableSeats(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return event.getAvailableSeats();
    }

}
