package com.management.hcmk24cntt1_hoquockhai_002.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class HomeController {

    @GetMapping("/")
    public String toEmployeeList() {
        return "redirect:/employees/list";
    }
}
