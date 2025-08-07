package com.eventregistration.registration_service.model;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "registrations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonSerialize // تسلسل الكائن إلى JSON

public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;

    @NotBlank
    private String participantName;

    @Email
    @NotBlank
    private String participantEmail;



    private LocalDate registrationDate;
}
