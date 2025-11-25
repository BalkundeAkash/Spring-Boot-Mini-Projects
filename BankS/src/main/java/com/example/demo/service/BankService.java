package com.example.demo.service;

import com.example.demo.entity.Bank;

public interface BankService {

	void saveCustomer(Bank bank);

	void deletedBank(int id);

	Bank getBank(int id);

}
