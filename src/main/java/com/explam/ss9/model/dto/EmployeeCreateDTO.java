package com.explam.ss9.model.dto;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeCreateDTO {

    @NotBlank(message = "Họ và tên nhân viên không được để trống")
    private String fullName;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Định dạng email không hợp lệ")
    private String email;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(03|05|07|08|09)\\d{8}$", message = "Số điện thoại không hợp lệ (phải gồm 10 số và bắt đầu bằng 03,05,07,08,09)")
    private String phone;

    @NotNull(message = "Lương không được để trống")
    @Min(value = 5000000, message = "Lương tối thiểu phải từ 5.000.000 VNĐ")
    private Long salary;

    @NotNull(message = "Mã phòng ban không được để trống")
    private Long departmentId;
}