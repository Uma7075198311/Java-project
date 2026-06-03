package com.service;

import com.dao.ReservationDAO;
import com.interfaces.ReseravtionOperations;
import com.model.Reservation;
import com.util.DataStore;
import com.util.FileManager;
import java.util.Scanner;

public class ReservationService implements ReseravtionOperations {
	Scanner sc = new Scanner(System.in);
	ReservationDAO dao = new ReservationDAO();

	public void addReservation() {

		System.out.print("ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		for (Reservation r : DataStore.reservations) {
			if (r.getId() == id) {
				System.out.println("Duplicate ID");
				return;
			}
		}

		System.out.print("Name: ");
		String name = sc.nextLine();

		System.out.print("Contact: ");
		String contact = sc.nextLine();

		System.out.print("Room Type: ");
		String room = sc.nextLine();

		Reservation r = new Reservation(id, name, contact, room, "Booked");

		dao.save(r);
		FileManager.save();

		System.out.println("Reservation Added");
	}

	public void updateReservation() {
		System.out.println("Update Feature Coming Soon");
	}

	public void deleteReservation() {

		System.out.print("Enter ID: ");
		int id = sc.nextInt();

		dao.delete(id);
		FileManager.save();

		System.out.println("Deleted Successfully");
	}

	public void searchReservation() {

		System.out.print("Enter ID: ");
		int id = sc.nextInt();

		for (Reservation r : DataStore.reservations) {
			if (r.getId() == id) {
				System.out.println(r);
				return;
			}
		}

		System.out.println("Not Found");
	}

	public void viewReservations() {

		for (Reservation r : DataStore.reservations) {
			System.out.println(r);
		}
	}
}
