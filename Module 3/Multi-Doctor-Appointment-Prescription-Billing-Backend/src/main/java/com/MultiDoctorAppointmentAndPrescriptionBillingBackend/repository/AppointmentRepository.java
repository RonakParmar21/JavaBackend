package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Appointment;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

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

    boolean existsByDoctorIdAndAppointmentDateAndTimeSlotAndAppointmentStatus(
            Long doctorId,
            LocalDate appointmentDate,
            LocalTime timeSlot,
            AppointmentStatus appointmentStatus
    );
    Page<Appointment> findByDoctorId(Long id, Pageable pageable);
    Page<Appointment> findByPatientId(Long id, Pageable pageable);
    Page<Appointment> findByAppointmentStatusAndAppointmentDate(
            AppointmentStatus status,
            LocalDate appointmentDate,
            Pageable pageable
    );
    List<Appointment> findByDoctorIdAndAppointmentStatusAndAppointmentDateBetween(
            Long doctorId,
            AppointmentStatus status,
            LocalDate startDate,
            LocalDate endDate
    );

    @Modifying
    @Query("""
            UPDATE
                Appointment a
            SET
                a.appointmentStatus = :newStatus,
                a.updatedAt = CURRENT_TIMESTAMP
            WHERE
                a.doctor.department.id = :departmentId
            AND
                a.appointmentStatus = :currentStatus
            """)
    void cancelBookedAppointmentByDepartmentId(
            @Param("departmentId") Long departmentId,
            @Param("currentStatus") AppointmentStatus currentStatus,
            @Param("newStatus") AppointmentStatus newStatus
    );

}
