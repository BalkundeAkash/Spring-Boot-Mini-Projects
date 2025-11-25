package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

	EmployeeService employeeService = new EmployeeService();

	@PostMapping("addEmp")
	String addEmployee(@RequestBody Employee e) {
		return employeeService.saveEmployee(e);

	}

	@GetMapping("getEmp")
	public Employee getEmployee() {
		return employeeService.getEmployee();

	}
}
