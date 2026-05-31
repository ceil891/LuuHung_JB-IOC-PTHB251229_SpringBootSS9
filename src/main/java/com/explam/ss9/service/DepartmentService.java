package com.explam.ss9.service;

import com.explam.ss9.model.Department;
import com.explam.ss9.model.dto.DepartmentDTO;
import com.explam.ss9.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department createDepartment(DepartmentDTO dto) {
        Department department = Department.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
        return departmentRepository.save(department);
    }
}