package com.example.patientservice.service;

import com.example.patientservice.dto.PatientRequest;
import com.example.patientservice.dto.PatientResponse;
import com.example.patientservice.entity.Patient;
import com.example.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public PatientResponse create(PatientRequest request) {
        Patient patient = new Patient(request.fullName(), request.dateOfBirth(), request.gender(),
                request.phoneNumber(), request.address(), request.medicalHistory());
        Patient saved = repository.save(patient);
        return new PatientResponse(saved.getId(), saved.getFullName(), saved.getAddress(), saved.getMedicalHistory());
    }
}
