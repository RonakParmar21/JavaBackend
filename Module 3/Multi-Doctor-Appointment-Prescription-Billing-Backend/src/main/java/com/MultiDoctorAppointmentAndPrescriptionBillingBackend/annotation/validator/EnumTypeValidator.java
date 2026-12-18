package com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.validator;

import com.MultiDoctorAppointmentAndPrescriptionBillingBackend.annotation.ValidEnumType;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class EnumTypeValidator implements ConstraintValidator<ValidEnumType, String> {
    private Set<String> acceptedValues;

    @Override
    public void initialize(ValidEnumType constraintAnnotation) {
        acceptedValues = Arrays.stream(constraintAnnotation.enumClass().getEnumConstants())
                .map(Enum::name)
                .collect(Collectors.toSet());
    }

    @Override
    public boolean isValid(String enumVal, ConstraintValidatorContext constraintValidatorContext) {
        if (enumVal == null || enumVal.isBlank()) return true;
        return acceptedValues.contains(enumVal.trim().toUpperCase());
    }
}
