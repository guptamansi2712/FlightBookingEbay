package com.example.flightbooking.api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BookingRequest(
		@NotBlank(message = "flightNumber is required")
		String flightNumber,

		@NotBlank(message = "passengerName is required")
		String passengerName,

		@NotBlank(message = "passengerEmail is required")
		@Email(message = "passengerEmail must be a valid email address")
		String passengerEmail,

		@Min(value = 1, message = "seatCount must be at least 1")
		int seatCount
) {
}
