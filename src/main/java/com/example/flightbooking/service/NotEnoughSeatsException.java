package com.example.flightbooking.service;

public class NotEnoughSeatsException extends RuntimeException {

	public NotEnoughSeatsException(String message) {
		super(message);
	}
}
