package com.validation.custom;


import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class EnrollmentService {

    public String enroll(EnrollmentRequest request) {
        return "Enrolled " + request.getStudentName().trim()
                + " with roll number " + request.getRollNumber().trim();
    }
}