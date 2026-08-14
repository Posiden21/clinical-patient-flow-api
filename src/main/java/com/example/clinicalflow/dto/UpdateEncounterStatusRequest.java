package com.example.clinicalflow.dto;

import com.example.clinicalflow.model.EncounterStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateEncounterStatusRequest {

    @NotNull
    private EncounterStatus status;

    public EncounterStatus getStatus() {
        return status;
    }

    public void setStatus(EncounterStatus status) {
        this.status = status;
    }
}
