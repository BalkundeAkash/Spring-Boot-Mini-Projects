package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@PostMapping("student/opeAccount")
	String openAccount(@RequestBody Student s) {
		if (s.getAge() < 18) {
			return s.getName() + " your not eligible to vote your age is" + s.getAge();
		}
		return "Your are eligible to vote";
	}
}

class Student {
	private int age;
	private String name;
	private String address;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}
