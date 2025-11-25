package com.example.demo.service;

import com.example.demo.entity.Employee;

public class EmployeeService {

	public String saveEmployee(Employee employee) {

		return "Employee added";
	}

	public Employee getEmployee() {
		Employee e = new Employee();
		e.setName("Akash");
		e.setEmail("a@gmail.com");
		e.setAddress("pune");

		return e;
	}

}
