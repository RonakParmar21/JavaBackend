package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
