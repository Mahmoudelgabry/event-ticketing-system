package com.eventservice.event_service.controller;

import com.eventservice.event_service.model.Event;
import com.eventservice.event_service.service.EventService;
import com.eventservice.event_service.repository.EventRepository;
import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;
    private final EventRepository eventRepository;


    public EventController(EventService eventService , EventRepository eventRepository) {
        this.eventService = eventService;
        this.eventRepository = eventRepository;
    }

    @PostMapping
    public ResponseEntity<Event> createEvent(@Valid @RequestBody Event event) {
        return ResponseEntity.ok(eventService.createEvent(event));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<Event>> getUpcomingEvents() {
        return ResponseEntity.ok(eventService.getUpcomingEvents());
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancelEvent(@PathVariable Long id) {
        eventService.cancelEvent(id);
        return ResponseEntity.ok("Event canceled successfully.");
    }
    
    @PutMapping("/{id}/reschedule")
    public ResponseEntity<Event> rescheduleEvent(@PathVariable Long id, @RequestParam("newDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate newDate) {
    return ResponseEntity.ok(eventService.rescheduleEvent(id, newDate));
    }
    @PutMapping("/{id}/decreaseSeats")
    public ResponseEntity<Integer> decreaseSeats(@PathVariable Long id) {
    System.out.println("🔥 HIT: decreaseSeats for Event ID = " + id);
    int remainingSeats = eventService.decreaseAvailableSeats(id);
    return ResponseEntity.ok(remainingSeats);
    } 

    @GetMapping("/{id}/seats")
    public ResponseEntity<Integer> getAvailableSeats(@PathVariable Long id) {
    Event event = eventRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));

    return ResponseEntity.ok(event.getAvailableSeats());
    }
    



}
