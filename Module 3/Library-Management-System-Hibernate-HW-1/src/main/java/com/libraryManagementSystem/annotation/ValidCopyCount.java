package com.libraryManagementSystem.annotation;

import com.libraryManagementSystem.annotation.validator.CopyCountValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CopyCountValidator.class)
@Target({ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCopyCount {
    String message() default "Available copies cannot exceed total copies.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
