package com.eventregistration.registration_service.controller;

import com.eventregistration.registration_service.model.Registration;
import com.eventregistration.registration_service.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<Registration> registerParticipant(@Valid @RequestBody Registration registration) {
        return ResponseEntity.ok(registrationService.registerParticipant(registration));
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Registration>> getParticipantsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(registrationService.getParticipantsByEvent(eventId));
    }

}
