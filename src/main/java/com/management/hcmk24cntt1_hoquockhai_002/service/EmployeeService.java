package com.management.hcmk24cntt1_hoquockhai_002.service;

import com.management.hcmk24cntt1_hoquockhai_002.dto.EmployeeDto;
import com.management.hcmk24cntt1_hoquockhai_002.entity.Employee;
import com.management.hcmk24cntt1_hoquockhai_002.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //create
    public void createEmployee(EmployeeDto employeeDto) {
        Employee employee = new Employee(
                employeeDto.getId(),
                employeeDto.getFullName(),
                employeeDto.getPosition(),
                employeeDto.getSalary(),
                employeeDto.getAvatar()
        );

        employeeRepository.save(employee);
    }

    // read
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(String id) {
        return employeeRepository.findById(id);
    }

    //update
    public void updateEmployee(String id, EmployeeDto employeeDto) {
        Employee employee = new Employee(
                employeeDto.getId(),
                employeeDto.getFullName(),
                employeeDto.getPosition(),
                employeeDto.getSalary(),
                employeeDto.getAvatar()
        );

        employeeRepository.update(id, employee);
    }

    // delete
    public void deleteEmployee(String id) {
        employeeRepository.delete(id);
    }
}
