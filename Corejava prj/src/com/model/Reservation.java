package com.model;

public class Reservation {
	private int id;
	private String name;
	private String contact;
	private String roomType;
	private String status;

	public Reservation(int id, String name, String contact, String roomType, String status) {

		this.id = id;
		this.name = name;
		this.contact = contact;
		this.roomType = roomType;
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getContact() {
		return contact;
	}

	public String getRoomType() {
		return roomType;
	}

	public String getStatus() {
		return status;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}

	@Override
	public String toString() {
		return id + "," + name + "," + contact + "," + roomType + "," + status;
	}
}
