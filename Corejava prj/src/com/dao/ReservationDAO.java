package com.dao;

import com.model.Reservation;
import com.util.DataStore;

public class ReservationDAO {
	public void save(Reservation r) {
		DataStore.reservations.add(r);
	}

	public void delete(int id) {
		DataStore.reservations.removeIf(r -> r.getId() == id);
	}
}
