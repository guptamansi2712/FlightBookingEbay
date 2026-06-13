package com.example.flightbooking.api;

import com.example.flightbooking.model.Booking;
import com.example.flightbooking.service.BookingService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

	private final BookingService bookingService;

	public BookingController(BookingService bookingService) {
		this.bookingService = bookingService;
	}

	@PostMapping
	public ResponseEntity<BookingResponse> bookFlight(@Valid @RequestBody BookingRequest request) {
		Booking booking = bookingService.bookFlight(request);
		return ResponseEntity
				.created(URI.create("/api/bookings/" + booking.bookingId()))
				.body(BookingResponse.from(booking));
	}
}
