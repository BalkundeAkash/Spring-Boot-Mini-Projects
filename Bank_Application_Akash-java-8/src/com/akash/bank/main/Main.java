package com.akash.bank.main;

import java.util.Scanner;

import com.akash.bank.entity.User;
import com.akash.bank.service.UserService;
import com.akash.bank.service.UserServiceImpl;

public class Main {

	private static Scanner scanner = new Scanner(System.in);
	static Main main = new Main();
	static UserService userService = new UserServiceImpl();

	public static void main(String[] args) {

		UserService userService = new UserServiceImpl();

		while (true) {
			System.out.println("Enter Your UserName");
			String username = scanner.next();

			System.out.println("Enter Your Password");
			String password = scanner.next();

			User user = userService.login(username, password);

			if (user != null && user.getRole().equals("admin")) {
				main.initAdmin();
			} else if (user != null && user.getRole().equals("user")) {

				main.initCustomer();
			}

			else {
				System.out.println("login Failed");
			}
		}

	}

	private void initAdmin() {
		boolean flag = true;

		while (flag) {
			System.out.println("1.Exit / Logout");
			System.out.println("2. Create a Customer account");

			int selectedOption = scanner.nextInt();

			switch (selectedOption) {
			case 1:
				flag = false;
				System.out.println("You Have Successfully logged out");
				break;

			case 2:
				main.addNewCustomer();
				break;
			default:
				System.out.println("Wrong Choice");
			}
		}
	}

	private void addNewCustomer() {
		System.out.println("Enter Your UserName");
		String username = scanner.next();

		System.out.println("Enter Your Password");
		String password = scanner.next();

		System.out.println("Enter Contact Number");
		String contact = scanner.next();

		boolean result = userService.addNewCustomer(username, password, contact);
		if (result) {
			System.out.println("Customer Account is created...");
		} else {
			System.out.println("Customer Creation added");
		}

	}

	private void initCustomer() {
		boolean flag = true;

		while (flag) {
			System.out.println("1. Exit / Logout");

			int selectedOption = scanner.nextInt();

			switch (selectedOption) {
			case 1:
				flag = false;
				System.out.println("You Have Successfully logged out");
				break;

			case 2:
				main.addNewCustomer();
				break;
			default:
				System.out.println("Wrong Choice");
			}

		}
	}
}
