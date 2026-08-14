package com.example.clinicalflow.dto;

public record PatientSummary(
        Long id,
        String firstName,
        String lastName,
        Integer age,
        String medicalRecordNumber
) {
}
