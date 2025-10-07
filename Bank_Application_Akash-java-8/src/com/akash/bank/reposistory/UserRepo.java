package com.akash.bank.reposistory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.akash.bank.entity.User;

public class UserRepo {

	private static Set<User> users = new HashSet<>();

	static {
		User user1 = new User("admin", "admin", "123456", "admin", 0);
		User user2 = new User("user1", "user1", "1234567", "user", 10000);
		User user3 = new User("user2", "user2", "12345678", "user", 12000);
		User user4 = new User("user3", "user3", "123456789", "user", 500000);

		users.add(user1);
		users.add(user2);
		users.add(user3);
		users.add(user4);

	}

	public void printUsers() {
		System.out.println(users);
	}

	public User login(String userName, String password) {
		List<User> finallist = users.stream()
				.filter(user -> user.getUserName().equals(userName) && user.getPassWord().equals(password))
				.collect(Collectors.toList());

		if (!finallist.isEmpty()) {
			return finallist.get(0);
		} else {
			return null;
		}

	}

	public boolean addNewCustomer(String userName, String passWord, String contact) {
		User user = new User(userName, passWord, contact, "user", 500);
		return users.add(user);

	}
}
