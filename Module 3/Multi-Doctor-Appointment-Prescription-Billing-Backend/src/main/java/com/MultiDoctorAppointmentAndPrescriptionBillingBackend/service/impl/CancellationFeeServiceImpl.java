package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.CancellationFeeResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.CancellationFee;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.BadRequestException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.ResourceNotFoundException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.CancellationFeeRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.CancellationFeeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CancellationFeeServiceImpl implements CancellationFeeService {
    private final CancellationFeeRepository cancellationFeeRepository;
    private final ModelMapper modelMapper;

    @Override
    public CancellationFeeResponseDTO getFeeByAppointmentId(Long appointmentId) {
        CancellationFee fee = cancellationFeeRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Cancellation fee not found for appointment id: " + appointmentId));
        return modelMapper.map(fee, CancellationFeeResponseDTO.class);
    }

    @Override
    public List<CancellationFeeResponseDTO> getFeesByPatientAndStatus(Long patientId, PaidStatus paidStatus) {
        return cancellationFeeRepository.findByAppointmentPatientIdAndPaidStatus(patientId, paidStatus)
                .stream()
                .map(cancellationFee -> modelMapper.map(cancellationFee, CancellationFeeResponseDTO.class))
                .toList();
    }

    @Override
    public BigDecimal getTotalUnpaidFeesByPatient(Long patientId) {
        BigDecimal total = cancellationFeeRepository.sumFeesByPatientIdAndStatus(patientId, PaidStatus.UNPAID);
        return total != null ? total : BigDecimal.ZERO;
    }

    @Override
    @Transactional
    public CancellationFeeResponseDTO payFee(Long feeId) {
        CancellationFee fee = findFeeById(feeId);
        if (fee.getPaidStatus() != PaidStatus.UNPAID)
            throw new BadRequestException("Only UNPAID fees can be paid. Current status: " + fee.getPaidStatus());

        fee.setPaidStatus(PaidStatus.PAID);
        CancellationFee saved = cancellationFeeRepository.save(fee);
        return modelMapper.map(saved, CancellationFeeResponseDTO.class);
    }

    @Override
    @Transactional
    public CancellationFeeResponseDTO waiveFee(Long feeId, String reason) {
        CancellationFee fee = findFeeById(feeId);
        if (fee.getPaidStatus() != PaidStatus.UNPAID)
            throw new BadRequestException("Only UNPAID fees can be paid. Current status: " + fee.getPaidStatus());

        fee.setPaidStatus(PaidStatus.WAIVED);
        fee.setReason(fee.getReason() + " | Waived: " + reason);
        CancellationFee saved = cancellationFeeRepository.save(fee);
        return modelMapper.map(saved, CancellationFeeResponseDTO.class);
    }

    private CancellationFee findFeeById(Long id) {
        return cancellationFeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cancellation fee not found with id: " + id));
    }
}
