package com.service;

import java.util.Scanner;
import java.util.HashMap;

public class UserService {
	private HashMap<String, String> users = new HashMap<>();
	Scanner sc = new Scanner(System.in);

	public void register() {

		System.out.print("Username: ");
		String u = sc.nextLine();

		System.out.print("Password: ");
		String p = sc.nextLine();

		users.put(u, p);

		System.out.println("Registration Successful");
	}

	public boolean login() {

		System.out.print("Username: ");
		String u = sc.nextLine();

		System.out.print("Password: ");
		String p = sc.nextLine();

		if (users.containsKey(u) && users.get(u).equals(p)) {
			System.out.println("Login Successful");
			return true;
		}

		System.out.println("Invalid Login");
		return false;
	}
}
