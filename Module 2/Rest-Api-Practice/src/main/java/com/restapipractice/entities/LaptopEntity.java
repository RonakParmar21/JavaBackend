package com.restapipractice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "laptops")
public class LaptopEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String brand;

    @Column(nullable = false, length = 150)
    private String modelName;

    @Column(nullable = false, length = 100)
    private String processor;

    @Column(nullable = false)
    private Integer ramSize;

    @Column(nullable = false)
    private Integer storageSize;

    @Column(nullable = false, length = 50)
    private String storageType;

    @Column(nullable = false)
    private Double screenSize;

    @Column(nullable = false, length = 100)
    private String operatingSystem;

    @Column(length = 150)
    private String graphicsCard;

    private Integer batteryCapacity;
    private Double weight;

    @Column(length = 50)
    private String color;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stockQuantity;
    private LocalDate releaseDate;
    private Integer warrantyMonth;

    @Column(nullable = false)
    private Boolean isAvailable;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDate createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDate updatedAt;
}
