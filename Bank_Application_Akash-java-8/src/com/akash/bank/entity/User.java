package com.akash.bank.entity;

public class User {

	private String userName;
	private String passWord;
	private String contactNumber;
	private String role;
	private double accountBalance;

	public User(String userName, String passWord, String contactNumber, String role, double accountBalance) {
		super();
		this.userName = userName;
		this.passWord = passWord;
		this.contactNumber = contactNumber;
		this.role = role;
		this.accountBalance = accountBalance;
	}

	@Override
	public String toString() {
		return "User [userName=" + userName + ", passWord=" + passWord + ", contactNumber=" + contactNumber + ", role="
				+ role + ", accountBalance=" + accountBalance + "]";
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassWord() {
		return passWord;
	}

	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double accountBalance) {
		this.accountBalance = accountBalance;
	}

}
