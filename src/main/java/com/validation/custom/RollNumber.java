package com.validation.custom;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = RollNumberValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface RollNumber
{

    String message() default "must follow format YYYY-DEPT-NNN (e.g., 2026-CS-042)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
