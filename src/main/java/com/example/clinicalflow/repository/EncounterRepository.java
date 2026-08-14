package com.example.clinicalflow.repository;

import com.example.clinicalflow.model.Encounter;
import com.example.clinicalflow.model.EncounterStatus;
import java.util.Collection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EncounterRepository extends JpaRepository<Encounter, Long> {

    List<Encounter> findByDepartmentIdAndStatusInOrderByArrivedAtAsc(
            Long departmentId,
            Collection<EncounterStatus> statuses
    );
}
