package com.libraryManagementSystem.annotation.validator;

import com.libraryManagementSystem.annotation.ValidIsbn;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator implements ConstraintValidator<ValidIsbn, String> {
    @Override
    public boolean isValid(String isbn, ConstraintValidatorContext constraintValidatorContext) {
        if (isbn == null || isbn.isBlank()) return true;

        String cleaned = isbn.replaceAll("-", "").trim();
        return cleaned.matches("^(\\d{10}|\\d{13})$");
    }
}
