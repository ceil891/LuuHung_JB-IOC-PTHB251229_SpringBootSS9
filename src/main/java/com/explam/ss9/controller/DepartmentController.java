package com.explam.ss9.controller;


import com.explam.ss9.model.ApiResponse;
import com.explam.ss9.model.Department;
import com.explam.ss9.model.dto.DepartmentDTO;
import com.explam.ss9.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@Valid @RequestBody DepartmentDTO dto) {
        Department department = departmentService.createDepartment(dto);

        ApiResponse<Department> response = ApiResponse.<Department>builder()
                .status("SUCCESS")
                .message("Tạo phòng ban thành công")
                .data(department)
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}