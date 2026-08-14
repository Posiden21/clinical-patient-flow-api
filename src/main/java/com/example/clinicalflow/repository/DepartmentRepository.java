package com.example.clinicalflow.repository;

import com.example.clinicalflow.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
