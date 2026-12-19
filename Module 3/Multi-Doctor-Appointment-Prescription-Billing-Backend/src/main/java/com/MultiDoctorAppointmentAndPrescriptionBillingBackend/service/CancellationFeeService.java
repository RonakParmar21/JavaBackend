package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.CancellationFeeResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;

import java.math.BigDecimal;
import java.util.List;

public interface CancellationFeeService {
    CancellationFeeResponseDTO getFeeByAppointmentId(Long appointmentId);
    List<CancellationFeeResponseDTO> getFeesByPatientAndStatus(Long patientId, PaidStatus paidStatus);
    BigDecimal getTotalUnpaidFeesByPatient(Long patientId);
    CancellationFeeResponseDTO payFee(Long feeId);
    CancellationFeeResponseDTO waiveFee(Long feeId, String reason);
}
