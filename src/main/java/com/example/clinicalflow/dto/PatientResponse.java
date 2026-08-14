package com.example.clinicalflow.dto;

import java.time.Instant;

public record PatientResponse(
        Long id,
        String firstName,
        String lastName,
        Integer age,
        String medicalRecordNumber,
        Instant createdAt
) {
}
