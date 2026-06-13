# Flight Booking API

A small Spring Boot REST API for booking seats on known flights. The app uses in-memory storage only, seeds a few flights at startup, and prevents overbooking within a single application instance.

## Requirements

- Java 17+
- No global Maven install required. Use the included Maven wrapper.

## How to Run

```bash
./mvnw spring-boot:run
```

The service starts on:

```text
http://localhost:8080
```

## Seeded Flights

The app creates this test data in memory on startup:

| Flight number | Origin | Destination | Seats |
| --- | --- | --- | --- |
| AI101 | DEL | BOM | 3 |
| UK202 | BLR | DEL | 5 |
| 6E303 | HYD | MAA | 2 |

All booking requests assume the client already knows the flight number.

## Book a Flight

```bash
curl -i -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "AI101",
    "passengerName": "Mansi Gupta",
    "passengerEmail": "mansi@example.com",
    "seatCount": 1
  }'
```

Successful response:

```http
HTTP/1.1 201 Created
Location: /api/bookings/{bookingId}
Content-Type: application/json
```

```json
{
  "bookingId": "generated-uuid",
  "flightNumber": "AI101",
  "passengerName": "Mansi Gupta",
  "passengerEmail": "mansi@example.com",
  "seatCount": 1,
  "bookedAt": "2026-06-13T15:30:00Z"
}
```

## Error Examples

Missing or invalid fields return `400 Bad Request`:

```bash
curl -i -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "",
    "passengerName": "",
    "passengerEmail": "not-an-email",
    "seatCount": 0
  }'
```

Unknown flights return `404 Not Found`:

```bash
curl -i -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "ZZ999",
    "passengerName": "Mansi Gupta",
    "passengerEmail": "mansi@example.com",
    "seatCount": 1
  }'
```

Overbooking returns `409 Conflict`:

```bash
curl -i -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "6E303",
    "passengerName": "Mansi Gupta",
    "passengerEmail": "mansi@example.com",
    "seatCount": 3
  }'
```

## API Design Notes

- `POST /api/bookings` creates a booking.
- In-memory flight and booking repositories are used; data resets when the app restarts.
- Seat reservation is synchronized per flight to avoid overbooking in a single running app instance.
- The task did not require APIs to retrieve bookings, cancel bookings, authenticate users, or search flights.

## What I Would Improve With More Time

- Add automated controller and service tests for success, validation, missing flight, and overbooking scenarios.
- Add booking retrieval and cancellation if the product scope requires it.
- Persist flights and bookings in a database.
- Add idempotency keys to avoid duplicate bookings from client retries.
- Add structured logging, metrics, and API documentation through OpenAPI.
- Expand the passenger model and add stronger validation around passenger details.
