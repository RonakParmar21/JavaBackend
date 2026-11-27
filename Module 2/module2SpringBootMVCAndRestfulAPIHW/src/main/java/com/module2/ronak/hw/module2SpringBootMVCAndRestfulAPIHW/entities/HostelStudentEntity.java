package com.module2.ronak.hw.module2SpringBootMVCAndRestfulAPIHW.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "hostelstudents")
public class HostelStudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Integer age;
    private LocalDate dob;
    private Boolean isActive;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;
}
