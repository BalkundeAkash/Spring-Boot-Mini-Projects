package com.example.demo.service;

import com.example.demo.entity.Customer;

public class CustomerService {

	public String addCustomer(Customer customer) {

		System.out.println("Save in the DB");
		
		return "Saved In DB";
	}

}
