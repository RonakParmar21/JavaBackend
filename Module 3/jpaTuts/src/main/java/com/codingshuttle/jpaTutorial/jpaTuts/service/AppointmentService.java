package com.codingshuttle.jpaTutorial.jpaTuts.service;

import com.codingshuttle.jpaTutorial.jpaTuts.entities.Appointment;
import com.codingshuttle.jpaTutorial.jpaTuts.entities.Doctor;
import com.codingshuttle.jpaTutorial.jpaTuts.entities.Patient;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.AppointmentRepository;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.DoctorRepository;
import com.codingshuttle.jpaTutorial.jpaTuts.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long patientId, Long doctorId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentRepository.save(appointment);

        return appointment;
    }
}
