package com.libraryManagementSystem.annotation;

import com.libraryManagementSystem.annotation.validator.IsbnValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Constraint(validatedBy = {IsbnValidator.class})
public @interface  ValidIsbn {
    String message() default "Enter isbn is not valid.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
