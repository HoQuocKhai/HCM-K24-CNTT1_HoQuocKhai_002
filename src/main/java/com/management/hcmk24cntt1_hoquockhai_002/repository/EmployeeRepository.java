package com.management.hcmk24cntt1_hoquockhai_002.repository;

import com.management.hcmk24cntt1_hoquockhai_002.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {
    private List<Employee> employees;

    public EmployeeRepository(List<Employee> employees) {
        this.employees = employees;

        save(new Employee("NV123", "Ho Quoc Khai", "Full", 1000000, "avc"));
    }

    //create
    public void save(Employee employee) {
        employees.add(employee);
    }

    //read
    public List<Employee> findAll() {
        return employees;
    }

    public Employee findById(String id) {
        return employees.stream()
                .filter(employee -> employee.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // update
    public void update(String id, Employee newEmployee) {
        employees = employees.stream()
                .map(e -> e.getId().equalsIgnoreCase(id) ? newEmployee : e)
                .toList();
    }

    // delete
    public void delete(String id) {
        employees.removeIf(employee -> employee.getId().equalsIgnoreCase(id));
    }

}
