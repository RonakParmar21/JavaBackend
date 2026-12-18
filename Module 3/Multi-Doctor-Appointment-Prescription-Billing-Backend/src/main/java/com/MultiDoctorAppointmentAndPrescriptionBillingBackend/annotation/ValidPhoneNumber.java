package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.validator.PhoneNumbervalidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PhoneNumbervalidator.class)
public @interface ValidPhoneNumber {
    String message() default "Please enter valid phone number.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
