package com.example.clinicalflow.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.clinicalflow.dto.CreatePatientRequest;
import com.example.clinicalflow.exception.DuplicateResourceException;
import com.example.clinicalflow.model.Patient;
import com.example.clinicalflow.repository.PatientRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    @Test
    void createPatientSavesSyntheticPatient() {
        CreatePatientRequest request = patientRequest();
        Patient savedPatient = patient(1L);

        when(patientRepository.findByMedicalRecordNumber("SYN-123456")).thenReturn(Optional.empty());
        when(patientRepository.save(org.mockito.ArgumentMatchers.any(Patient.class))).thenReturn(savedPatient);

        var response = patientService.createPatient(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.medicalRecordNumber()).isEqualTo("SYN-123456");

        ArgumentCaptor<Patient> captor = ArgumentCaptor.forClass(Patient.class);
        verify(patientRepository).save(captor.capture());
        assertThat(captor.getValue().getFirstName()).isEqualTo("Avery");
    }

    @Test
    void createPatientRejectsDuplicateMedicalRecordNumber() {
        CreatePatientRequest request = patientRequest();

        when(patientRepository.findByMedicalRecordNumber("SYN-123456"))
                .thenReturn(Optional.of(patient(1L)));

        assertThatThrownBy(() -> patientService.createPatient(request))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessage("Medical record number already exists");
    }

    private CreatePatientRequest patientRequest() {
        CreatePatientRequest request = new CreatePatientRequest();
        request.setFirstName("Avery");
        request.setLastName("Morgan");
        request.setAge(31);
        request.setMedicalRecordNumber("SYN-123456");
        return request;
    }

    private Patient patient(Long id) {
        Patient patient = new Patient();
        patient.setId(id);
        patient.setFirstName("Avery");
        patient.setLastName("Morgan");
        patient.setAge(31);
        patient.setMedicalRecordNumber("SYN-123456");
        return patient;
    }
}
