package com.example.clinicalflow.controller;

import com.example.clinicalflow.dto.DepartmentQueueResponse;
import com.example.clinicalflow.service.DepartmentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/{id}/queue")
    public DepartmentQueueResponse getQueue(@PathVariable Long id) {
        return departmentService.getQueue(id);
    }
}
