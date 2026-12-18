package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    /*
    - check if patient already exists by email or phone number
    - get a patient by email
    - get a patient by phone number
    - get all active patients with pagination
    - search active patients whose full name contains a keyword
     */
}
