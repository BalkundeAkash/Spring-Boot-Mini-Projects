package com.akash.bank.service;

import com.akash.bank.entity.User;
import com.akash.bank.reposistory.UserRepo;

public class UserServiceImpl  implements UserService{

	private UserRepo userRepo = new UserRepo();
	
	@Override
	public void printusers() {
		// TODO Auto-generated method stub
		userRepo.printUsers();
		
	}

	@Override
	public User login(String userName, String passWord) {
		// TODO Auto-generated method stub
		return userRepo.login(userName, passWord);
		
	}

	@Override
	public boolean addNewCustomer(String userName, String passWord, String contact) {
		// TODO Auto-generated method stub
		
		return userRepo.addNewCustomer(userName, passWord, contact);
		
	}

}
