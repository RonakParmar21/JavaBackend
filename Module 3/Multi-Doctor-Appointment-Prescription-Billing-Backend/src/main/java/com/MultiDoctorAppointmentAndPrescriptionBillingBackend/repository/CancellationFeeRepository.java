package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.CancellationFee;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface CancellationFeeRepository extends JpaRepository<CancellationFee, Long> {
    /*
    - get the cancellation fee by appointment ID
    - check if cancellation fee already exists for an appointment id
    - get all cancellation fees for a specific patient id by paid status
    - get the total sum of UNPAID cancellation fees for specific patient ID
     */

    Optional<CancellationFee> findByAppointmentId(Long appointmentId);
    boolean existsByAppointmentId(Long appointmentId);
    List<CancellationFee> findByAppointmentPatientIdAndPaidStatus(Long patientId, PaidStatus status);

    @Query("""
            SELECT
                COALESCE(SUM(c.amount), 0)
            FROM
                CancellationFee c
            WHERE
                c.appointment.patient.id = :patientId
            AND
                c.paidStatus = :paidStatus
            """)
    BigDecimal sumFeesByPatientIdAndStatus(
            @Param("patientId") Long patientId,
            @Param("paidStatus") PaidStatus paidStatus
    );
}
