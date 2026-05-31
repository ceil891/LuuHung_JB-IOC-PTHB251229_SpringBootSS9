package com.explam.ss9.service;

import com.explam.ss9.exception.DuplicateResourceException;
import com.explam.ss9.exception.ResourceNotFoundException;
import com.explam.ss9.model.Department;
import com.explam.ss9.model.Employee;
import com.explam.ss9.model.dto.EmployeeCreateDTO;
import com.explam.ss9.repository.DepartmentRepository;
import com.explam.ss9.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public Employee createEmployee(EmployeeCreateDTO dto) {
      if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }

      Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Phòng ban không tồn tại"));

        Employee employee = Employee.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .department(department)
                .build();

        return employeeRepository.save(employee);
    }
}