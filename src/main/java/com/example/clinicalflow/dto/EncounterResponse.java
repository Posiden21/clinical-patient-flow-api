package com.example.clinicalflow.dto;

import com.example.clinicalflow.model.EncounterStatus;
import java.time.Instant;

public record EncounterResponse(
        Long id,
        PatientSummary patient,
        DepartmentSummary department,
        EncounterStatus status,
        String chiefComplaint,
        Instant arrivedAt
) {
}
