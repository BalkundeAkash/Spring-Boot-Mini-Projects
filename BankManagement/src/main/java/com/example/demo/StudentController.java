package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@PostMapping("studet/openAccount")
	String openAccount(@RequestBody Student s) {
		if (s.getAge() < 18) {
			return s.getName() + "Your not eligible to vote because your age is " + s.getAge();
		}
		return s.getName() + "Your are eligible for voting";

	}
}

	class Student {
		private int age;
		private String name;
		private String address;

		void setAge(int age) 
		{
			this.age = age;
		}

		int getAge()
		{
			return age;
		}

		void setName(String name) 
		{
			this.name = name;
		}

		String getName()
		{
			return name;
		}

		void setAddress(String address) 
		{
			this.address = address;
		}

		String getAddress() {
			return address;
		}

	}

