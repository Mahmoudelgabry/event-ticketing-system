package com.eventnotification.notification_service.controller;

import com.eventnotification.notification_service.model.Notification;
import com.eventnotification.notification_service.Repository.NotificationRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @PostMapping
    public void receiveNotification(@RequestBody Notification notification) {
        notificationRepository.save(notification);
        System.out.println("📥 Saved notification from REST: " + notification.getParticipantEmail());
    }
}


