package com.codingshuttle.jpaTutorial.jpaTuts.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    @ManyToOne // Owning side
    @ToString.Exclude
    @JsonIgnore
    @JoinColumn(nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY) // Owning side
    @ToString.Exclude
    @JoinColumn(nullable = false)
    @JsonIgnore
    private Doctor doctor;
}
