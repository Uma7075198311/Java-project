package com.util;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import com.model.Reservation;

public class FileManager {
	public static void save() {

		try {
			File folder = new File("data");
			if (!folder.exists()) {
				folder.mkdir();
			}

			PrintWriter pw = new PrintWriter(new FileWriter("data/reservations.txt"));

			for (Reservation r : DataStore.reservations) {
				pw.println(r);
			}

			pw.close();

		} catch (Exception e) {
			System.out.println("File Error");
		}
	}
}
