package com.example.flightbooking.model;

public class Flight {

	private final String flightNumber;
	private final String origin;
	private final String destination;
	private final int totalSeats;
	private int bookedSeats;

	public Flight(String flightNumber, String origin, String destination, int totalSeats) {
		this.flightNumber = flightNumber;
		this.origin = origin;
		this.destination = destination;
		this.totalSeats = totalSeats;
		this.bookedSeats = 0;
	}

	public synchronized boolean reserveSeats(int requestedSeats) {
		if (requestedSeats > availableSeats()) {
			return false;
		}
		bookedSeats += requestedSeats;
		return true;
	}

	public String getFlightNumber() {
		return flightNumber;
	}

	public String getOrigin() {
		return origin;
	}

	public String getDestination() {
		return destination;
	}

	public int getTotalSeats() {
		return totalSeats;
	}

	public synchronized int getBookedSeats() {
		return bookedSeats;
	}

	public synchronized int availableSeats() {
		return totalSeats - bookedSeats;
	}
}
