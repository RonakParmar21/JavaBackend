package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.validator;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.ValidPhoneNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumbervalidator implements ConstraintValidator<ValidPhoneNumber, String> {
    @Override
    public boolean isValid(String phoneNumber, ConstraintValidatorContext constraintValidatorContext) {
        if (phoneNumber == null || phoneNumber.isBlank()) return true;
        return phoneNumber.matches("^[6-9]\\{9}$");
    }
}
