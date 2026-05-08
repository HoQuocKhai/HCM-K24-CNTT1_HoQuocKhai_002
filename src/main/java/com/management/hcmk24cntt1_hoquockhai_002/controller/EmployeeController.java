package com.management.hcmk24cntt1_hoquockhai_002.controller;

import com.management.hcmk24cntt1_hoquockhai_002.dto.EmployeeDto;
import com.management.hcmk24cntt1_hoquockhai_002.entity.Employee;
import com.management.hcmk24cntt1_hoquockhai_002.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // read
    @GetMapping("/list")
    public String getList(Model model) {
        model.addAttribute("employees", employeeService.getAll());
        return "employee/list";
    }

    // create
    @GetMapping("/create")
    public String showFormCreate(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee/create";
    }

    @PostMapping("/create")
    public String createNewEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employeeDto,
            BindingResult result,
            Model model
            ) {

        if (result.hasErrors()) {
            return "employee/create";
        }

        employeeService.createEmployee(employeeDto);

        return "employee/create";
    }

    // update
    @PostMapping("/update")
    public String updateEmployee(String id,
                                 @Valid @ModelAttribute("employee") EmployeeDto employeeDto,
                                 BindingResult result,
                                 Model model) {
        if (result.hasErrors()) {
            return "employee/create";
        }

        employeeService.updateEmployee(id, employeeDto);

        return "employee/update";
    }

    // delete
    @PostMapping("/delete")
    public void deleteEmployee(String id) {
        employeeService.deleteEmployee(id);
    }
}
