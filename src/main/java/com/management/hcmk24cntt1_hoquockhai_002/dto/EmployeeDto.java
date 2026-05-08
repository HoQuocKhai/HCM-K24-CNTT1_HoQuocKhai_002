package com.management.hcmk24cntt1_hoquockhai_002.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EmployeeDto {
    @Pattern(regexp = "^NV+S", message = "Mã nhân viên phải bất đầu bằng NV.")
    private String id;

    @NotBlank(message = "Tên nhân viên bắt buộc phải nhập.")
    @Size(min = 5, max = 50, message = "Tên nhân viên phải từ 5 đến 50 ký tự.")
    private String fullName;

    @NotBlank(message = "Vị trí bắt buộc phải nhập.")
    private String position;

    @DecimalMin(value = "0", message = "Lương phải là số thực và lớn hơn 0.")
    private double salary;

    private String avatar;


    public EmployeeDto(String id, String fullName, String position, double salary, String avatar) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.avatar = avatar;
    }

    public EmployeeDto(String fullName, String position, double salary, String avatar) {
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.avatar = avatar;
    }

    public EmployeeDto() {
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
