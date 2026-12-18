package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.validator.EnumTypeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EnumTypeValidator.class)
public @interface ValidEnumType {
    String message() default "Invalid value provided for enum field.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    Class<? extends Enum<?>> enumClass();
}
