package com.validation.validAnnotation;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserSignupRequest {

    // Rejects missing/null ID (e.g., {"userId": null, ...} or omitted field)
    @NotNull(message = "userId must not be null")
    private Long userId;

    // Rejects null, "", and whitespace-only "   "
    @NotBlank(message = "fullName must not be blank")
    private String fullName;

    // Allows null on its own, so combine with @NotBlank when email is required
    @NotBlank(message = "email must not be blank")
    @Email(message = "email must be a valid email address")
    private String email;

    // Optional field: null is allowed, but if provided it must look like an email
    @Email(message = "recoveryEmail must be a valid email address")
    private String recoveryEmail;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRecoveryEmail() {
        return recoveryEmail;
    }

    public void setRecoveryEmail(String recoveryEmail) {
        this.recoveryEmail = recoveryEmail;
    }
}