package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

@RestController
public class CustomerController {

	@PostMapping("customer/openAccount")
	String openAccount(@RequestBody Customer customer) {
		CustomerService customerService = new CustomerService();

		String msg = customerService.addCustomer(customer);
		return msg;
	}

}
