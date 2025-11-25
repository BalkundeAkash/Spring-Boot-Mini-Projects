package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

	@PostMapping("bank/openAccount")
	String openAccount(@RequestBody Customer customer) {

		if (customer.getAge() < 18  && customer.getAddress().equals("pune") )
			return customer.getName() + "Your not eligible to openAccount";

		return customer.getName() + " your account is opened" + customer.getAge();
	}
}

class Customer {
	private String name;
	private int age;
	private String address;
	private String email;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}