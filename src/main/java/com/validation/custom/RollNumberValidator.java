package com.validation.custom;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

public class RollNumberValidator implements ConstraintValidator<RollNumber, String>
{

    private static final Pattern ROLL_PATTERN = Pattern.compile("^\\d{4}-(CS|EC|ME|IT)-\\d{3}$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Let @NotNull / @NotBlank own null/blank validation
        if (value == null || value.isBlank()) {
            return true;
        }
        return ROLL_PATTERN.matcher(value.trim()).matches();
    }
}