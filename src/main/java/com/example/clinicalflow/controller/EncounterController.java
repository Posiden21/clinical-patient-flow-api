package com.example.clinicalflow.controller;

import com.example.clinicalflow.dto.CreateEncounterRequest;
import com.example.clinicalflow.dto.EncounterResponse;
import com.example.clinicalflow.dto.UpdateEncounterStatusRequest;
import com.example.clinicalflow.service.EncounterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/encounters")
public class EncounterController {

    private final EncounterService encounterService;

    public EncounterController(EncounterService encounterService) {
        this.encounterService = encounterService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EncounterResponse createEncounter(@Valid @RequestBody CreateEncounterRequest request) {
        return encounterService.createEncounter(request);
    }

    @GetMapping("/{id}")
    public EncounterResponse getEncounter(@PathVariable Long id) {
        return encounterService.getEncounter(id);
    }

    @PatchMapping("/{id}/status")
    public EncounterResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEncounterStatusRequest request
    ) {
        return encounterService.updateStatus(id, request);
    }
}
