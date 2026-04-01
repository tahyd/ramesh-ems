package com.ems.demo.controllers;

import com.ems.demo.entities.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
  @GetMapping("/employee")
    public Employee getEmployee(){
        Employee e = new Employee();
        e.setEmployeeId(12);
        e.setEmployeeName("ee");
        return e;
    }
}
