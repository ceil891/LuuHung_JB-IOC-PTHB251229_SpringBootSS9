package com.explam.ss9.controller;

import com.explam.ss9.model.ApiResponse;
import com.explam.ss9.model.Employee;
import com.explam.ss9.model.dto.EmployeeCreateDTO;
import com.explam.ss9.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO dto) {
        Employee employee = employeeService.createEmployee(dto);

        ApiResponse<Employee> response = ApiResponse.<Employee>builder()
                .status("SUCCESS")
                .message("Thêm mới nhân viên thành công")
                .data(employee)
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}