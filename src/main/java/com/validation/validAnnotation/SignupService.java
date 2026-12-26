package com.validation.validAnnotation;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SignupService {

    public String register(UserSignupRequest request) {
        return "Registered user #" + request.getUserId()
                + " (" + request.getFullName().trim() + ") with email " + request.getEmail();
    }
}