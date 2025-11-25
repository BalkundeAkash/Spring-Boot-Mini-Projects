package com.example.demo;

public class EmployeeService {

	public String addAccount(Employee employee) {

		if (employee.getAddress().equals("pune")) {
			System.out.println("Saving in DataBase");
			return "Account is opened" + "City:->" + employee.getAddress();
		}
		System.out.println("invalid Address ");
		return "invalid Input ";
	}
}
