package com.eventregistration.registration_service.Kafka;

import com.eventregistration.registration_service.model.Registration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, Registration> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, Registration> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendRegistration(Registration registration) {
        kafkaTemplate.send("registration-topic", registration);
        System.out.println("📤 Sent registration to Kafka: " + registration.getParticipantEmail());
    }
      public void sendSeatsFullNotification(Long eventId) {
        Registration fake = new Registration();
        fake.setEventId(eventId);
        fake.setParticipantName("SYSTEM"); // نستخدمه للتمييز
        fake.setParticipantEmail("Event is now full");

        kafkaTemplate.send("registration-topic", fake);
        System.out.println("⚠️ Sent SEATS_FULL (via Registration) to Kafka for Event ID: " + eventId);
    }

}
