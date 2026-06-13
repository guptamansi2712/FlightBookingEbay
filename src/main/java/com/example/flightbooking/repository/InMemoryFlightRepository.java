package com.example.flightbooking.repository;

import com.example.flightbooking.model.Flight;
import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryFlightRepository {

	private final Map<String, Flight> flights = new ConcurrentHashMap<>();

	@PostConstruct
	void seedFlights() {
		flights.put("AI101", new Flight("AI101", "DEL", "BOM", 3));
		flights.put("UK202", new Flight("UK202", "BLR", "DEL", 5));
		flights.put("6E303", new Flight("6E303", "HYD", "MAA", 2));
	}

	public Optional<Flight> findByFlightNumber(String flightNumber) {
		return Optional.ofNullable(flights.get(flightNumber));
	}
}
