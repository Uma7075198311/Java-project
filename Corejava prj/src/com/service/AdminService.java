package com.service;

import java.util.Scanner;

import com.util.DataStore;

public class AdminService {
	Scanner sc = new Scanner(System.in);

	private String adminUser = "admin";
	private String adminPass = "admin123";

	public boolean adminLogin() {

		System.out.print("Admin Username: ");
		String u = sc.nextLine();

		System.out.print("Admin Password: ");
		String p = sc.nextLine();

		return u.equals(adminUser) && p.equals(adminPass);
	}

	public void adminMenu(ReservationService rs) {

		while (true) {

			System.out.println("\n--- ADMIN MENU ---");
			System.out.println("1. View All");
			System.out.println("2. Search");
			System.out.println("3. Delete");
			System.out.println("4. Logout");

			int ch = sc.nextInt();

			switch (ch) {

			case 1 -> rs.viewReservations();
			case 2 -> rs.searchReservation();
			case 3 -> rs.deleteReservation();
			case 4 -> {
				return;
			}

			default -> System.out.println("Invalid");
			}
		}
	}
}
