package com.libraryManagementSystem.annotation.validator;

import com.libraryManagementSystem.annotation.ValidCopyCount;
import com.libraryManagementSystem.dto.request.BookRequestDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CopyCountValidator implements ConstraintValidator<ValidCopyCount, BookRequestDTO> {
    @Override
    public boolean isValid(BookRequestDTO bookRequestDTO, ConstraintValidatorContext constraintValidatorContext) {

        if (bookRequestDTO == null || bookRequestDTO.getTotalCopies() == null || bookRequestDTO.getAvailableCopies() == null) {
            return true;
        }

        boolean valid = bookRequestDTO.getAvailableCopies() <= bookRequestDTO.getTotalCopies();
        if (!valid) {
            constraintValidatorContext.disableDefaultConstraintViolation();
            constraintValidatorContext.buildConstraintViolationWithTemplate(constraintValidatorContext.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("availableCopies")
                    .addConstraintViolation();
        }

        return valid;
    }
}
