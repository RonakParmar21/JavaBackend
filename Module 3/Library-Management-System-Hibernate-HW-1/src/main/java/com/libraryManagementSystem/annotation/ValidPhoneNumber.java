package com.libraryManagementSystem.annotation;

import com.libraryManagementSystem.annotation.validator.PhoneNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PhoneNumberValidator.class)
public @interface ValidPhoneNumber {
    String message() default "Enter phone number is not valid.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
