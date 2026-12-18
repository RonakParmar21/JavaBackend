package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    /*
    - check if a doctor already has a booked appointment on a specific date and time slot
    - get all appointments for a specific doctor id with pagination
    - get all appointments for a specific patient id with pagination
    - get all appointments by status(BOOKED, COMPLETED, CANCELLED, NO_SHOW) on a specific date
    - get all upcoming BOOKED appointments for a doctor between two dates
    - bulk cancel all BOOKED appointments for doctors in specific department id
     */
}
