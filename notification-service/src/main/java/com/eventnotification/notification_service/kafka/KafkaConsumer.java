package com.eventnotification.notification_service.kafka;

import com.eventnotification.notification_service.model.Notification;
import com.eventnotification.notification_service.Repository.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// مهم: أنشئ نسخة مطابقة لـ Registration
import com.eventnotification.notification_service.model.Registration;

@Component
public class KafkaConsumer {

    private final NotificationRepository notificationRepository;

    public KafkaConsumer(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @KafkaListener(
        topics = "registration-topic",
        groupId = "notification-group",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(Registration registration) {
        if (registration == null) {
            System.err.println("❌ Received null registration");
            return;
        }

        try {
            Notification notification = new Notification();
            notification.setEventId(registration.getEventId());
            notification.setParticipantName(registration.getParticipantName());
            notification.setParticipantEmail(registration.getParticipantEmail());

            notificationRepository.save(notification);

            if ("SYSTEM".equals(registration.getParticipantName())) {
                System.out.println("⚠️ [SEATS_FULL] Event is now full: " + registration.getEventId());
            } else {
                System.out.println("📥 [REGISTRATION] Saved: " + registration.getParticipantEmail());
            }

        } catch (Exception e) {
            System.err.println("❌ Error while saving notification: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
