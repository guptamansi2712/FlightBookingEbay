package com.example.flightbooking.repository;

import com.example.flightbooking.model.Booking;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryBookingRepository {

	private final Map<String, Booking> bookings = new ConcurrentHashMap<>();

	public Booking save(Booking booking) {
		bookings.put(booking.bookingId(), booking);
		return booking;
	}
}
