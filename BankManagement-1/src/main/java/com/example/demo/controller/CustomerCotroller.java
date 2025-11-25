package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;
import com.example.demo.service.CustomerService;

@RestController
public class CustomerCotroller {

	@Autowired
	CustomerService cs;

	@PostMapping("customer")
	String addCustomer(@RequestBody Customer c) {
		cs.saveCustomer(c);
		return "Customer Added";
	}

	@GetMapping("customer/{id}")
	Customer getCustomer(@PathVariable int id) {

		Customer c = cs.getCustomer(id);
		return c;
	}

	@DeleteMapping("customer/{id}")
	String detelteCustomer(@PathVariable int id) {
		cs.deleteCusomter(id);
		return "Customer Deleted";
	}

}
