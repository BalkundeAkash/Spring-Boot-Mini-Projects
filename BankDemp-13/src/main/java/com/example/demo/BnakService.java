package com.example.demo;

public class BnakService {

	public String addAccount(Customer customer) {

		if (customer.getAge() < 18 && customer.getAddress().equals("pune")) {

			System.out.println("Not eligible");
			return customer.getName() + "Your Not eligible to openaccuont  your city is" + customer.getAddress();

		}
		System.out.println("Adding data in DB");
		return customer.getName() + "your account is opened" + "Age:" + customer.getAge() + "City:"
				+ customer.getAddress();

	}
}
