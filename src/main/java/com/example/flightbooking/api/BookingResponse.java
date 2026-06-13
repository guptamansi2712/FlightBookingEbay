package com.example.flightbooking.api;

import com.example.flightbooking.model.Booking;
import java.time.Instant;

public record BookingResponse(
		String bookingId,
		String flightNumber,
		String passengerName,
		String passengerEmail,
		int seatCount,
		Instant bookedAt
) {
	public static BookingResponse from(Booking booking) {
		return new BookingResponse(
				booking.bookingId(),
				booking.flightNumber(),
				booking.passengerName(),
				booking.passengerEmail(),
				booking.seatCount(),
				booking.bookedAt()
		);
	}
}
