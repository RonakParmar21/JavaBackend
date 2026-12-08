package com.restapipractice.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeNumberValidator implements ConstraintValidator<PrimeNumberValidation, Integer> {

    public boolean isValid(Integer integer, ConstraintValidatorContext constraintValidatorContext) {
        if (integer == null) return true;
        if (integer <= 1) return false;
        for (int i = 2; i <= Math.sqrt(integer); i++)
            if (integer % i == 0) return false;

        return true;
    }
}
