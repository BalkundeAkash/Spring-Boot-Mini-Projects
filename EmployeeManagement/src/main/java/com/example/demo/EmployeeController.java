package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class EmployeeController {

	@PostMapping("addEmployee")
	String addEmployee(@RequestBody Employee e) {

		EmployeeService es = new EmployeeService();
		String msg = es.saveEmployee(e);
		return msg;

	}

	class EmployeeService {
		String saveEmployee(Employee e) {
			if (e.getAge() > 18) {
				return e.getName() + "u  r account is created";
			}
			return e.getName() + "u r  not eligible";
		}
	}
}
