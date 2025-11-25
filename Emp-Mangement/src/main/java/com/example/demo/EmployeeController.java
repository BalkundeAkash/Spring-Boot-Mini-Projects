package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

	@PostMapping("Employee/openAccount")
	String openAccount(@RequestBody Employee employee) {
		EmployeeService employeeService = new EmployeeService();
		String address = employeeService.addAccount(employee);
		return address;
	}
}
