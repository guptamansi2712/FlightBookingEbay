package com.example.flightbooking.service;

import com.example.flightbooking.api.BookingRequest;
import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.Flight;
import com.example.flightbooking.repository.InMemoryBookingRepository;
import com.example.flightbooking.repository.InMemoryFlightRepository;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

	private final InMemoryFlightRepository flightRepository;
	private final InMemoryBookingRepository bookingRepository;

	public BookingService(InMemoryFlightRepository flightRepository, InMemoryBookingRepository bookingRepository) {
		this.flightRepository = flightRepository;
		this.bookingRepository = bookingRepository;
	}

	public Booking bookFlight(BookingRequest request) {
		Objects.requireNonNull(request, "booking request must not be null");

		String flightNumber = request.flightNumber().trim().toUpperCase();
		Flight flight = flightRepository.findByFlightNumber(flightNumber)
				.orElseThrow(() -> new FlightNotFoundException("Flight " + flightNumber + " was not found"));

		int seatCount = request.seatCount();
		if (!flight.reserveSeats(seatCount)) {
			throw new NotEnoughSeatsException("Flight " + flightNumber
					+ " has only " + flight.availableSeats() + " seats available");
		}

		Booking booking = new Booking(
				UUID.randomUUID().toString(),
				flightNumber,
				request.passengerName().trim(),
				request.passengerEmail().trim(),
				seatCount,
				Instant.now()
		);
		return bookingRepository.save(booking);
	}
}
