package com.example.clinicalflow.service;

import com.example.clinicalflow.dto.CreatePatientRequest;
import com.example.clinicalflow.dto.PatientResponse;
import com.example.clinicalflow.exception.DuplicateResourceException;
import com.example.clinicalflow.exception.ResourceNotFoundException;
import com.example.clinicalflow.model.Patient;
import com.example.clinicalflow.repository.PatientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Transactional
    public PatientResponse createPatient(CreatePatientRequest request) {
        patientRepository.findByMedicalRecordNumber(request.getMedicalRecordNumber())
                .ifPresent(patient -> {
                    throw new DuplicateResourceException("Medical record number already exists");
                });

        Patient patient = new Patient();
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setAge(request.getAge());
        patient.setMedicalRecordNumber(request.getMedicalRecordNumber());

        return toResponse(patientRepository.save(patient));
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> listPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatient(Long id) {
        return patientRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
    }

    PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getAge(),
                patient.getMedicalRecordNumber(),
                patient.getCreatedAt()
        );
    }
}
