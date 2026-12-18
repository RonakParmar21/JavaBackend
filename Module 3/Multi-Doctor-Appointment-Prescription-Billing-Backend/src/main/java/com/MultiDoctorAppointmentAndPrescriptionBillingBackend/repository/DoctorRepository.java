package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    /*
    - get all available doctors by department name
    - get all available doctors by department id with pagination
    - get doctors whose specialization contains a keyword
    - get doctors with a consultation fee less than or equal to a given amount
    - soft delete all doctors belonging to a given department id
     */
}
