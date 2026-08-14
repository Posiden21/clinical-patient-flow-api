package com.example.clinicalflow.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.example.clinicalflow.model.Department;
import com.example.clinicalflow.model.Encounter;
import com.example.clinicalflow.model.EncounterStatus;
import com.example.clinicalflow.model.Patient;
import com.example.clinicalflow.repository.DepartmentRepository;
import com.example.clinicalflow.repository.EncounterRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @Mock
    private EncounterRepository encounterRepository;

    @Mock
    private EncounterMapper encounterMapper;

    @InjectMocks
    private DepartmentService departmentService;

    @Test
    void getQueueReturnsActiveEncounterCount() {
        Department emergency = department();
        Encounter waitingEncounter = encounter(emergency, EncounterStatus.WAITING);

        when(departmentRepository.findById(1L)).thenReturn(Optional.of(emergency));
        when(encounterRepository.findByDepartmentIdAndStatusInOrderByArrivedAtAsc(
                org.mockito.ArgumentMatchers.eq(1L),
                org.mockito.ArgumentMatchers.anyCollection()
        )).thenReturn(List.of(waitingEncounter));
        when(encounterMapper.toDepartmentSummary(emergency))
                .thenReturn(new com.example.clinicalflow.dto.DepartmentSummary(1L, "Emergency", "Ground Floor"));
        when(encounterMapper.toResponse(waitingEncounter))
                .thenReturn(new com.example.clinicalflow.dto.EncounterResponse(
                        1L,
                        new com.example.clinicalflow.dto.PatientSummary(1L, "Maya", "Stone", 42, "SYN-000001"),
                        new com.example.clinicalflow.dto.DepartmentSummary(1L, "Emergency", "Ground Floor"),
                        EncounterStatus.WAITING,
                        "Synthetic test scenario",
                        waitingEncounter.getArrivedAt()
                ));

        var queue = departmentService.getQueue(1L);

        assertThat(queue.queueSize()).isEqualTo(1);
        assertThat(queue.encounters()).hasSize(1);
    }

    private Department department() {
        Department department = new Department();
        department.setId(1L);
        department.setName("Emergency");
        department.setLocation("Ground Floor");
        return department;
    }

    private Encounter encounter(Department department, EncounterStatus status) {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFirstName("Maya");
        patient.setLastName("Stone");
        patient.setAge(42);
        patient.setMedicalRecordNumber("SYN-000001");

        Encounter encounter = new Encounter();
        encounter.setId(1L);
        encounter.setPatient(patient);
        encounter.setDepartment(department);
        encounter.setStatus(status);
        encounter.setChiefComplaint("Synthetic test scenario");
        return encounter;
    }
}
