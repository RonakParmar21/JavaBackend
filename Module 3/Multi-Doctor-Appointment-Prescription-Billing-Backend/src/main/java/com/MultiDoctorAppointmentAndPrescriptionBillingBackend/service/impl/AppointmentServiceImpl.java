package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.impl;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.common.PagedResponse;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.request.AppointmentRequestDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.dto.response.AppointmentResponseDTO;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Appointment;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.CancellationFee;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Doctor;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.Patient;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.AppointmentStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.entity.type.PaidStatus;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.BadRequestException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception.ResourceNotFoundException;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.AppointmentRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.CancellationFeeRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.DoctorRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.repository.PatientRepository;
import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.service.AppointmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final CancellationFeeRepository cancellationFeeRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public AppointmentResponseDTO bookAppointment(AppointmentRequestDTO bookNewAppointment) {
        Doctor doctor = doctorRepository.findByIdAndIsAvailableTrue(bookNewAppointment.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + bookNewAppointment.getDoctorId()));

        Patient patient = patientRepository.findByIdAndIsActiveTrue(bookNewAppointment.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + bookNewAppointment.getPatientId()));

        boolean slotTaken = appointmentRepository.existsByDoctorIdAndAppointmentDateAndTimeSlotAndAppointmentStatus(
                doctor.getId(),
                bookNewAppointment.getAppointmentDate(),
                bookNewAppointment.getTimeSlot(),
                AppointmentStatus.BOOKED
        );

        if (slotTaken)
            throw new BadRequestException("Doctor is already booked for this date and time slot.");

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(bookNewAppointment.getAppointmentDate());
        appointment.setTimeSlot(bookNewAppointment.getTimeSlot());
        appointment.setAppointmentStatus(AppointmentStatus.BOOKED);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return modelMapper.map(savedAppointment, AppointmentResponseDTO.class);
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByDoctor(Long doctorId, int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Appointment> appointmentPage = appointmentRepository.findByDoctorId(doctorId, pageable);
        return buildPagedResponse(appointmentPage);
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByStatus(Long patientId, int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Appointment> appointmentPage = appointmentRepository.findByPatientId(patientId, pageable);
        return buildPagedResponse(appointmentPage);
    }

    @Override
    public PagedResponse<AppointmentResponseDTO> getAppointmentByStatusAndDate(AppointmentStatus appointmentStatus, LocalDate appointmentDate, int page, int size, String sortBy, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy != null && !sortBy.isBlank() ? sortBy : "id"));
        Page<Appointment> appointmentPage = appointmentRepository.findByAppointmentStatusAndAppointmentDate(appointmentStatus, appointmentDate, pageable);
        return buildPagedResponse(appointmentPage);
    }

    @Override
    @Transactional
    public AppointmentResponseDTO completeAppointment(Long id) {
        Appointment appointment = findAppointmentById(id);
        if (appointment.getAppointmentStatus() != AppointmentStatus.BOOKED)
            throw new BadRequestException("Only BOOKED appointments can be completed.");

        appointment.setAppointmentStatus(AppointmentStatus.COMPLETED);
        Appointment savedAppointmentStatus = appointmentRepository.save(appointment);

        return modelMapper.map(savedAppointmentStatus, AppointmentResponseDTO.class);
    }

    @Override
    @Transactional
    public AppointmentResponseDTO cancelAppointment(Long id, String reason) {
        Appointment appointment = findAppointmentById(id);
        if (appointment.getAppointmentStatus() != AppointmentStatus.BOOKED)
            throw new BadRequestException("Only BOOKED appointments can be cancelled.");

        appointment.setAppointmentStatus(AppointmentStatus.CANCELLED);
        Appointment savedAppointment = appointmentRepository.save(appointment);

        LocalDateTime appointmentDateTime = LocalDateTime.of(
                appointment.getAppointmentDate(),
                appointment.getTimeSlot()
        );
        long hoursUntil = Duration.between(LocalDateTime.now(), appointmentDateTime).toHours();

        if (hoursUntil < 24 && !cancellationFeeRepository.existsByAppointmentId(savedAppointment.getId())) {
            CancellationFee fee = new CancellationFee();
            fee.setAppointment(savedAppointment);
            fee.setAmount(BigDecimal.valueOf(200.00));
            fee.setPaidStatus(PaidStatus.UNPAID);
            fee.setReason("Late cancellation (less than 24 hours notice): " + reason);
            cancellationFeeRepository.save(fee);
        }

        return modelMapper.map(savedAppointment, AppointmentResponseDTO.class);
    }

    @Override
    @Transactional
    public AppointmentResponseDTO markNoShow(Long id) {
        Appointment appointment = findAppointmentById(id);
        if (appointment.getAppointmentStatus() != AppointmentStatus.BOOKED)
            throw new BadRequestException("Only BOOKED appointments can be marked as NO_SHOW.");

        appointment.setAppointmentStatus(AppointmentStatus.NO_SHOW);
        Appointment saved  = appointmentRepository.save(appointment);
        return modelMapper.map(saved, AppointmentResponseDTO.class);
    }

    private Appointment findAppointmentById(Long id){
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
    }

    private PagedResponse<AppointmentResponseDTO> buildPagedResponse(Page<Appointment> page) {
        List<AppointmentResponseDTO> content = page.getContent().stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDTO.class))
                .toList();

        return new PagedResponse<>(
                content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isLast()
        );
    }
}
