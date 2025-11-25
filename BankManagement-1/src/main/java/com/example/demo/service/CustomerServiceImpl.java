package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerRepository cr;

	@Override
	public void saveCustomer(Customer c) {
		// TODO Auto-generated method stub
		cr.save(c);
		
	}

	@Override
	public void deleteCusomter(int id) {
		// TODO Auto-generated method stub
		cr.deleteById(id);
	}

	@Override
	public Customer getCustomer(int id) {
		// TODO Auto-generated method stub
		Optional<Customer> c = cr.findById(id);
		Customer customer = c.get();
		return customer;
	}

}
