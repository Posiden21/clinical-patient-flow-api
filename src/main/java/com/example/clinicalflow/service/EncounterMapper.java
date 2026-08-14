package com.example.clinicalflow.service;

import com.example.clinicalflow.dto.DepartmentSummary;
import com.example.clinicalflow.dto.EncounterResponse;
import com.example.clinicalflow.dto.PatientSummary;
import com.example.clinicalflow.model.Department;
import com.example.clinicalflow.model.Encounter;
import com.example.clinicalflow.model.Patient;
import org.springframework.stereotype.Component;

@Component
public class EncounterMapper {

    public EncounterResponse toResponse(Encounter encounter) {
        return new EncounterResponse(
                encounter.getId(),
                toPatientSummary(encounter.getPatient()),
                toDepartmentSummary(encounter.getDepartment()),
                encounter.getStatus(),
                encounter.getChiefComplaint(),
                encounter.getArrivedAt()
        );
    }

    public DepartmentSummary toDepartmentSummary(Department department) {
        return new DepartmentSummary(
                department.getId(),
                department.getName(),
                department.getLocation()
        );
    }

    private PatientSummary toPatientSummary(Patient patient) {
        return new PatientSummary(
                patient.getId(),
                patient.getFirstName(),
                patient.getLastName(),
                patient.getAge(),
                patient.getMedicalRecordNumber()
        );
    }
}
