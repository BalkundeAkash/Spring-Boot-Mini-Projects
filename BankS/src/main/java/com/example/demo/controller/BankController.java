package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Bank;
import com.example.demo.service.BankService;

@RestController
public class BankController {

	@Autowired
	BankService bankService;

	@PostMapping("bank")
	String addBank(@RequestBody Bank bank) {
		bankService.saveCustomer(bank);
		return "Bank added";
	}

	@DeleteMapping("bank/{id}")
	String deletBank(@PathVariable int id) {
		bankService.deletedBank(id);
		return "Bank Deleted";
	}

	@GetMapping("bank/{id}")
	Bank getBank(@PathVariable int id) {
		Bank b = bankService.getBank(id);
		return b;
	}

}
