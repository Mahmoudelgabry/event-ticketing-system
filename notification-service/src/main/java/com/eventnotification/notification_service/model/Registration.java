package com.eventnotification.notification_service.model;

import lombok.Data;

@Data
public class Registration {
    private Long eventId;
    private String participantName;
    private String participantEmail;
}
