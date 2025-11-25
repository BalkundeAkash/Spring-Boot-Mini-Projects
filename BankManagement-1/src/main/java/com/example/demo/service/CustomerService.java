package com.example.demo.service;

import com.example.demo.entity.Customer;

public interface CustomerService {

	void saveCustomer(Customer c);

	void deleteCusomter(int id);

	Customer getCustomer(int id);

}
