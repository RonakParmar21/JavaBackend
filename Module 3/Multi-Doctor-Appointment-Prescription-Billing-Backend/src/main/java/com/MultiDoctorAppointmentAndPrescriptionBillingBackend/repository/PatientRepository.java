package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    /*
    - check if patient already exists by email or phone number
    - get a patient by email
    - get a patient by phone number
    - get all active patients with pagination
    - search active patients whose full name contains a keyword
     */

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByPhoneNo(String phone);
    boolean existsByEmailIgnoreCaseOrPhoneNo(String email, String phone);

    Optional<Patient> findByEmailIgnoreCase(String email);
    Optional<Patient> findByPhoneNo(String phone);
    Page<Patient> findByIsActiveTrue(Pageable pageable);
    Page<Patient> findByIsActiveTrueAndFullNameContainingIgnoreCase(String keyword, Pageable pageable);
    Optional<Patient> findByIdAndIsActiveTrue(Long id);
}
