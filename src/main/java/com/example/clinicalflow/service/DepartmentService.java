package com.example.clinicalflow.service;

import com.example.clinicalflow.dto.DepartmentQueueResponse;
import com.example.clinicalflow.exception.ResourceNotFoundException;
import com.example.clinicalflow.model.Department;
import com.example.clinicalflow.model.EncounterStatus;
import com.example.clinicalflow.repository.DepartmentRepository;
import com.example.clinicalflow.repository.EncounterRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentService {

    private static final List<EncounterStatus> ACTIVE_QUEUE_STATUSES = List.of(
            EncounterStatus.WAITING,
            EncounterStatus.IN_TRIAGE,
            EncounterStatus.IN_TREATMENT
    );

    private final DepartmentRepository departmentRepository;
    private final EncounterRepository encounterRepository;
    private final EncounterMapper encounterMapper;

    public DepartmentService(
            DepartmentRepository departmentRepository,
            EncounterRepository encounterRepository,
            EncounterMapper encounterMapper
    ) {
        this.departmentRepository = departmentRepository;
        this.encounterRepository = encounterRepository;
        this.encounterMapper = encounterMapper;
    }

    @Transactional(readOnly = true)
    public DepartmentQueueResponse getQueue(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        var encounters = encounterRepository.findByDepartmentIdAndStatusInOrderByArrivedAtAsc(
                        departmentId,
                        ACTIVE_QUEUE_STATUSES
                )
                .stream()
                .map(encounterMapper::toResponse)
                .toList();

        return new DepartmentQueueResponse(
                encounterMapper.toDepartmentSummary(department),
                encounters.size(),
                encounters
        );
    }
}
