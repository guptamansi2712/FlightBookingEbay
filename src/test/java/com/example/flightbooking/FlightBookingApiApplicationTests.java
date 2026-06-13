package com.example.flightbooking;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FlightBookingApiApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void contextLoads() {
	}

	@Test
	void booksKnownFlight() {
		ResponseEntity<String> response = postBooking("""
						{
						  "flightNumber": " ai101 ",
						  "passengerName": " Mansi Gupta ",
						  "passengerEmail": "mansi@example.com",
						  "seatCount": 1
						}
						""");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
		assertThat(response.getHeaders().getLocation()).isNotNull();
		assertThat(response.getBody()).contains("\"flightNumber\":\"AI101\"");
		assertThat(response.getBody()).contains("\"passengerName\":\"Mansi Gupta\"");
	}

	@Test
	void rejectsInvalidBookingRequest() {
		ResponseEntity<String> response = postBooking("""
						{
						  "flightNumber": "",
						  "passengerName": "",
						  "passengerEmail": "not-an-email",
						  "seatCount": 0
						}
						""");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		assertThat(response.getBody()).contains("flightNumber");
		assertThat(response.getBody()).contains("passengerEmail");
		assertThat(response.getBody()).contains("seatCount");
	}

	@Test
	void rejectsNullAndMissingRequiredFields() {
		ResponseEntity<String> response = postBooking("""
						{
						  "flightNumber": null,
						  "passengerName": null,
						  "passengerEmail": null
						}
						""");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
		assertThat(response.getBody()).contains("flightNumber");
		assertThat(response.getBody()).contains("passengerName");
		assertThat(response.getBody()).contains("passengerEmail");
		assertThat(response.getBody()).contains("seatCount is required");
	}

	@Test
	void returnsNotFoundForMissingFlight() {
		ResponseEntity<String> response = postBooking("""
						{
						  "flightNumber": "ZZ999",
						  "passengerName": "Mansi Gupta",
						  "passengerEmail": "mansi@example.com",
						  "seatCount": 1
						}
						""");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
		assertThat(response.getBody()).contains("Flight ZZ999 was not found");
	}

	@Test
	void preventsOverbooking() {
		ResponseEntity<String> response = postBooking("""
						{
						  "flightNumber": "6E303",
						  "passengerName": "Mansi Gupta",
						  "passengerEmail": "mansi@example.com",
						  "seatCount": 3
						}
						""");

		assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
		assertThat(response.getBody()).contains("has only 2 seats available");
	}

	private ResponseEntity<String> postBooking(String body) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		return restTemplate.postForEntity("/api/bookings", new HttpEntity<>(body, headers), String.class);
	}
}
