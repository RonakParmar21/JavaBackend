package com.libraryManagementSystem.annotation.validator;

import com.libraryManagementSystem.annotation.ValidEnum;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class EnumValidator implements ConstraintValidator<ValidEnum, String> {
    private Set<String> acceptedValues;

    @Override
    public void initialize(ValidEnum constraintAnnotation) {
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
