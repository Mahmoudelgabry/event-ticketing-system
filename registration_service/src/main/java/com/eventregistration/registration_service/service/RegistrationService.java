package com.eventregistration.registration_service.service;

import com.eventregistration.registration_service.Kafka.KafkaProducer;
import com.eventregistration.registration_service.model.Registration;
import com.eventregistration.registration_service.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final WebClient.Builder webClientBuilder;
    private final KafkaProducer kafkaProducer;

    public RegistrationService(RegistrationRepository registrationRepository,
                               WebClient.Builder webClientBuilder,
                               KafkaProducer kafkaProducer) {
        this.registrationRepository = registrationRepository;
        this.webClientBuilder = webClientBuilder;
        this.kafkaProducer = kafkaProducer;
    }

    public Registration registerParticipant(Registration registration) {
        // 🔍 تحقق أولاً هل فيه أماكن متاحة
        if (!hasAvailableSeats(registration.getEventId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Event is full. No available seats.");
            
        }

        // ✅ لو فيه أماكن، نسجل المشارك
        registration.setRegistrationDate(LocalDate.now());
        Registration saved = registrationRepository.save(registration);

        // 🔥 أرسل التسجيل إلى Kafka
        kafkaProducer.sendRegistration(saved);

        // ✅ قلل الكراسي في event-service
        Integer updatedSeats = webClientBuilder.build()
           .put()
           .uri("http://event-service/events/{id}/decreaseSeats", saved.getEventId())
           .retrieve()
           .bodyToMono(Integer.class)
           .block(); // ⏳ ننتظر الرد علشان نعرف عدد المقاعد بعد التسجيل


        if (updatedSeats != null && updatedSeats == 0) {
           System.out.println("📣 Seats are now 0, sending SEATS_FULL notification...");
           kafkaProducer.sendSeatsFullNotification(saved.getEventId());
        }


        return saved;
    }

    public List<Registration> getParticipantsByEvent(Long eventId) {
        return registrationRepository.findByEventId(eventId);
    }

   private boolean hasAvailableSeats(Long eventId) {
    try {
        Integer availableSeats = webClientBuilder.build()
            .get()
            .uri("http://event-service/events/{id}/seats", eventId)
            .retrieve()
            .bodyToMono(Integer.class)
            .block();

        return availableSeats != null && availableSeats > 0;

    } catch (WebClientResponseException.NotFound ex) {
        System.err.println("❌ Event ID " + eventId + " not found");
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
      }
  }

     
}
