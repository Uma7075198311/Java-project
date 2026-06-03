package com.main;

import java.util.Scanner;
import com.service.*;

public class HotelReservationSystem {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		UserService userService = new UserService();
		ReservationService rs = new ReservationService();
		AdminService adminService = new AdminService();

		while (true) {

			System.out.println("\n===== HOTEL SYSTEM =====");
			System.out.println("1.Register");
			System.out.println("2.Login");
			System.out.println("3.Add");
			System.out.println("4.Update");
			System.out.println("5.View");
			System.out.println("6.Admin");
			System.out.println("7.Exit");

			int ch = sc.nextInt();

			switch (ch) {

			case 1 -> {
				sc.nextLine();
				userService.register();
			}
			case 2 -> {
				sc.nextLine();
				userService.login();
			}
			case 3 -> rs.addReservation();
			case 4 -> rs.updateReservation();
			case 5 -> rs.viewReservations();

			case 6 -> {
				sc.nextLine();
				if (adminService.adminLogin()) {
					adminService.adminMenu(rs);
				} else {
					System.out.println("Invalid Admin");
				}
			}

			case 7 -> System.exit(0);

			default -> System.out.println("Invalid Choice");
			}
		}
	}
}
