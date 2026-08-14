package com.example.clinicalflow.service;

import com.example.clinicalflow.dto.CreateEncounterRequest;
import com.example.clinicalflow.dto.EncounterResponse;
import com.example.clinicalflow.dto.UpdateEncounterStatusRequest;
import com.example.clinicalflow.exception.ResourceNotFoundException;
import com.example.clinicalflow.model.Department;
import com.example.clinicalflow.model.Encounter;
import com.example.clinicalflow.model.Patient;
import com.example.clinicalflow.repository.DepartmentRepository;
import com.example.clinicalflow.repository.EncounterRepository;
import com.example.clinicalflow.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EncounterService {

    private final EncounterRepository encounterRepository;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;
    private final EncounterMapper encounterMapper;

    public EncounterService(
            EncounterRepository encounterRepository,
            PatientRepository patientRepository,
            DepartmentRepository departmentRepository,
            EncounterMapper encounterMapper
    ) {
        this.encounterRepository = encounterRepository;
        this.patientRepository = patientRepository;
        this.departmentRepository = departmentRepository;
        this.encounterMapper = encounterMapper;
    }

    @Transactional
    public EncounterResponse createEncounter(CreateEncounterRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        Encounter encounter = new Encounter();
        encounter.setPatient(patient);
        encounter.setDepartment(department);
        encounter.setChiefComplaint(request.getChiefComplaint());
        encounter.setStatus(request.getStatus());

        return encounterMapper.toResponse(encounterRepository.save(encounter));
    }

    @Transactional(readOnly = true)
    public EncounterResponse getEncounter(Long id) {
        return encounterRepository.findById(id)
                .map(encounterMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Encounter not found"));
    }

    @Transactional
    public EncounterResponse updateStatus(Long id, UpdateEncounterStatusRequest request) {
        Encounter encounter = encounterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Encounter not found"));

        encounter.setStatus(request.getStatus());
        return encounterMapper.toResponse(encounterRepository.save(encounter));
    }
}
