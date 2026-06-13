package com.example.flightbooking.api;

import com.example.flightbooking.service.FlightNotFoundException;
import com.example.flightbooking.service.NotEnoughSeatsException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
		List<String> messages = exception.getBindingResult()
				.getFieldErrors()
				.stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage())
				.toList();
		return error(HttpStatus.BAD_REQUEST, messages);
	}

	@ExceptionHandler(FlightNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleMissingFlight(FlightNotFoundException exception) {
		return error(HttpStatus.NOT_FOUND, List.of(exception.getMessage()));
	}

	@ExceptionHandler(NotEnoughSeatsException.class)
	public ResponseEntity<ErrorResponse> handleNotEnoughSeats(NotEnoughSeatsException exception) {
		return error(HttpStatus.CONFLICT, List.of(exception.getMessage()));
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleUnreadableJson() {
		return error(HttpStatus.BAD_REQUEST, List.of("Request body must be valid JSON"));
	}

	private ResponseEntity<ErrorResponse> error(HttpStatus status, List<String> messages) {
		return ResponseEntity
				.status(status)
				.body(ErrorResponse.of(status.value(), status.getReasonPhrase(), messages));
	}
}
