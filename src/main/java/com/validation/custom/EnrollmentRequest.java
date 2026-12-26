package com.validation.custom;


import jakarta.validation.constraints.NotBlank;

public class EnrollmentRequest {

    @NotBlank(message = "studentName is required")
    private String studentName;

    @NotBlank(message = "rollNumber is required")
    @RollNumber
    private String rollNumber;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }
}