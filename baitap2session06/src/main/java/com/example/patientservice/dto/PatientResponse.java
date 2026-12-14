package com.example.patientservice.dto;

public record PatientResponse(Long id, String fullName, String address, String medicalHistory) {
}
