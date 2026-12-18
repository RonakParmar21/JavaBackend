package com.libraryManagementSystem.annotation;

import com.libraryManagementSystem.annotation.validator.EnumValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Constraint(validatedBy = EnumValidator.class)
public @interface ValidEnum {

    Class<? extends Enum<?>> enumClass();
    String message() default  "Invalid value provided for enum field.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
