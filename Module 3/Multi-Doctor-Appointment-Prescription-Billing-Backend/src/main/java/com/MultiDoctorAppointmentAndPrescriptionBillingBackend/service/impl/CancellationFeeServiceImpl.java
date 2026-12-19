package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.CancellationFeeResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.CancellationFeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CancellationFeeServiceImpl implements CancellationFeeService {
    @Override
    public CancellationFeeResponseDTO getFeeByAppointmentId(Long appointmentId) {
        return null;
    }

    @Override
    public List<CancellationFeeResponseDTO> getFeesByPatientAndStatus(Long patientId, PaidStatus paidStatus) {
        return List.of();
    }

    @Override
    public BigDecimal getTotalUnpaidFeesByPatient(Long patientId) {
        return null;
    }

    @Override
    public CancellationFeeResponseDTO payFee(Long feeId) {
        return null;
    }

    @Override
    public CancellationFeeResponseDTO waiveFee(Long feeId, String reason) {
        return null;
    }
}
