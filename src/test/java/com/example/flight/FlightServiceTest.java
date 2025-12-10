package com.example.flight;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FlightServiceTest {

    private FlightService flightService;
    private Flight parisFlight;

    @BeforeEach
    void setUp() {
        flightService = new FlightService();
        parisFlight = new Flight("F100", "Paris",
                LocalDateTime.of(LocalDate.of(2025, 1, 1), LocalTime.of(10, 0)), 10);
        flightService.addFlight(parisFlight);
    }

    @Test
    void searchFlights_returnsFlightForMatchingDestinationAndDate() {
        List<Flight> result = flightService.searchFlights("Paris", LocalDate.of(2025, 1, 1));
        assertEquals(1, result.size());
        assertEquals(parisFlight, result.get(0));
    }

    @Test
    void searchFlights_returnsEmptyListWhenNoMatch() {
        List<Flight> result = flightService.searchFlights("London", LocalDate.of(2025, 1, 1));
        assertTrue(result.isEmpty());
    }

    @Test
    void bookFlight_reducesAvailableSeatsAndCreatesReservation() {
        Reservation reservation = flightService.bookFlight("John", parisFlight, 3);
        assertEquals(7, parisFlight.getAvailableSeats());
        assertEquals("John", reservation.getCustomerName());
        assertEquals(3, reservation.getSeatsBooked());
    }

    @Test
    void bookFlight_throwsExceptionWhenNotEnoughSeats() {
        assertThrows(IllegalArgumentException.class, () ->
                flightService.bookFlight("John", parisFlight, 20)
        );
    }
}
