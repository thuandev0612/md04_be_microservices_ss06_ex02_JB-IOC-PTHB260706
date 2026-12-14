package com.example.patientservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;

public record PatientRequest(
        @NotBlank String fullName,
        @PastOrPresent LocalDate dateOfBirth,
        String gender,
        String phoneNumber,
        String address,
        String medicalHistory) {
}
