package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Bank;
import com.example.demo.repository.BankRepository;

@Service
public class BankServiceImpl implements BankService {

	@Autowired
	BankRepository bankRepository;

	@Override
	public void saveCustomer(Bank bank) {
		// TODO Auto-generated method stub
		bankRepository.save(bank);

	}

	@Override
	public void deletedBank(int id) {
		// TODO Auto-generated method stub
		bankRepository.deleteById(id);
	}

	@Override
	public Bank getBank(int id) {
		// TODO Auto-generated method stub
		Optional<Bank> o = bankRepository.findById(id);
		Bank bank = o.get();

		return bank;
	}

}
