package com.example.clinicalflow.dto;

import java.util.List;

public record DepartmentQueueResponse(
        DepartmentSummary department,
        int queueSize,
        List<EncounterResponse> encounters
) {
}
