package com.example.clinicalflow.config;

import com.example.clinicalflow.model.Department;
import com.example.clinicalflow.model.Encounter;
import com.example.clinicalflow.model.EncounterStatus;
import com.example.clinicalflow.model.Patient;
import com.example.clinicalflow.repository.DepartmentRepository;
import com.example.clinicalflow.repository.EncounterRepository;
import com.example.clinicalflow.repository.PatientRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SyntheticDataSeeder {

    @Bean
    CommandLineRunner seedSyntheticData(
            PatientRepository patientRepository,
            DepartmentRepository departmentRepository,
            EncounterRepository encounterRepository
    ) {
        return args -> {
            if (patientRepository.count() > 0 || departmentRepository.count() > 0) {
                return;
            }

            Department emergency = department("Emergency", "Ground Floor");
            Department imaging = department("Imaging", "Second Floor");
            departmentRepository.saveAll(List.of(emergency, imaging));

            Patient maya = patient("Maya", "Stone", 42, "SYN-000001");
            Patient noah = patient("Noah", "Reed", 35, "SYN-000002");
            Patient lina = patient("Lina", "Brooks", 67, "SYN-000003");
            patientRepository.saveAll(List.of(maya, noah, lina));

            Encounter firstEncounter = encounter(
                    maya,
                    emergency,
                    EncounterStatus.WAITING,
                    "Synthetic shortness of breath scenario"
            );
            Encounter secondEncounter = encounter(
                    noah,
                    emergency,
                    EncounterStatus.IN_TRIAGE,
                    "Synthetic ankle injury scenario"
            );
            Encounter thirdEncounter = encounter(
                    lina,
                    imaging,
                    EncounterStatus.IN_TREATMENT,
                    "Synthetic imaging follow-up scenario"
            );

            encounterRepository.saveAll(List.of(firstEncounter, secondEncounter, thirdEncounter));
        };
    }

    private Department department(String name, String location) {
        Department department = new Department();
        department.setName(name);
        department.setLocation(location);
        return department;
    }

    private Patient patient(String firstName, String lastName, Integer age, String mrn) {
        Patient patient = new Patient();
        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setMedicalRecordNumber(mrn);
        return patient;
    }

    private Encounter encounter(
            Patient patient,
            Department department,
            EncounterStatus status,
            String chiefComplaint
    ) {
        Encounter encounter = new Encounter();
        encounter.setPatient(patient);
        encounter.setDepartment(department);
        encounter.setStatus(status);
        encounter.setChiefComplaint(chiefComplaint);
        return encounter;
    }
}
