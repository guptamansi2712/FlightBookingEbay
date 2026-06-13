package com.example.flightbooking.service;

import com.example.flightbooking.api.BookingRequest;
import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.Flight;
import com.example.flightbooking.repository.InMemoryBookingRepository;
import com.example.flightbooking.repository.InMemoryFlightRepository;
import java.time.Instant;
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
		Flight flight = flightRepository.findByFlightNumber(request.flightNumber())
				.orElseThrow(() -> new FlightNotFoundException("Flight " + request.flightNumber() + " was not found"));

		if (!flight.reserveSeats(request.seatCount())) {
			throw new NotEnoughSeatsException("Flight " + request.flightNumber()
					+ " has only " + flight.availableSeats() + " seats available");
		}

		Booking booking = new Booking(
				UUID.randomUUID().toString(),
				request.flightNumber(),
				request.passengerName(),
				request.passengerEmail(),
				request.seatCount(),
				Instant.now()
		);
		return bookingRepository.save(booking);
	}
}
