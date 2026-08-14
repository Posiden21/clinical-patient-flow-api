package com.example.clinicalflow.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum EncounterStatus {
    WAITING,
    IN_TRIAGE,
    IN_TREATMENT,
    DISCHARGED,
    CANCELLED;

    @JsonCreator
    public static EncounterStatus fromValue(String value) {
        if (value == null) {
            return null;
        }

        String normalized = value.trim()
                .toUpperCase()
                .replace("-", "_")
                .replace(" ", "_")
                .replaceAll("_+", "_");

        return EncounterStatus.valueOf(normalized);
    }
}
