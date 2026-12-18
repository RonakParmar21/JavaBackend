package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.CancellationFee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CancellationFeeRepository extends JpaRepository<CancellationFee, Long> {
    /*
    - get the cancellation fee by appointment ID
    - check if cancellation fee already exists for an appointment id
    - get all cancellation fees for a specific patient id by paid status
    - get the total sum of UNPAID cancellation fees for specific patient ID
     */
}
