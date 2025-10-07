package com.akash.bank.service;

import com.akash.bank.entity.User;

public interface UserService {

	public void printusers();

	public User login(String userName, String passWord);

	public boolean addNewCustomer(String userName, String passWord, String contact);

}
