package com.ebay.flightbookingapi.service;

import com.ebay.flightbookingapi.dto.BookingRequest;
import com.ebay.flightbookingapi.dto.CreateFlightRequest;
import com.ebay.flightbookingapi.exception.DuplicateFlightException;
import com.ebay.flightbookingapi.exception.FlightNotFoundException;
import com.ebay.flightbookingapi.exception.NoSeatsAvailableException;
import com.ebay.flightbookingapi.model.Booking;
import com.ebay.flightbookingapi.model.Flight;
import com.ebay.flightbookingapi.repository.FlightRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FlightServiceTest {

    private FlightRepository repository;
    private FlightService service;

    @BeforeEach
    void setup() {
        repository = new FlightRepository();
        service = new FlightService(repository);
    }

    @Test
    void createFlight_success() {

        CreateFlightRequest request =
                new CreateFlightRequest();

        request.setFlightNumber("AI101");
        request.setTotalSeats(2);

        Flight flight = service.createFlight(request);

        assertEquals("AI101", flight.getFlightNumber());
        assertEquals(2, flight.getAvailableSeats());
    }

    @Test
    void createFlight_duplicateFlight() {

        CreateFlightRequest request =
                new CreateFlightRequest();

        request.setFlightNumber("AI101");
        request.setTotalSeats(2);

        service.createFlight(request);

        assertThrows(
                DuplicateFlightException.class,
                () -> service.createFlight(request)
        );
    }

    @Test
    void bookTicket_success() {

        CreateFlightRequest flightRequest =
                new CreateFlightRequest();

        flightRequest.setFlightNumber("AI101");
        flightRequest.setTotalSeats(2);

        service.createFlight(flightRequest);

        BookingRequest bookingRequest =
                new BookingRequest();

        bookingRequest.setPassengerName("Seema");
        bookingRequest.setFlightNumber("AI101");

        Booking booking =
                service.bookTicket(bookingRequest);

        assertEquals(
                "Seema",
                booking.getPassengerName()
        );
    }

    @Test
    void bookTicket_noSeatsAvailable() {

        CreateFlightRequest flightRequest =
                new CreateFlightRequest();

        flightRequest.setFlightNumber("AI101");
        flightRequest.setTotalSeats(1);

        service.createFlight(flightRequest);

        BookingRequest request =
                new BookingRequest();

        request.setPassengerName("Seema");
        request.setFlightNumber("AI101");

        service.bookTicket(request);

        assertThrows(
                NoSeatsAvailableException.class,
                () -> service.bookTicket(request)
        );
    }

    @Test
    void bookTicket_flightNotFound() {

        BookingRequest request =
                new BookingRequest();

        request.setPassengerName("Seema");
        request.setFlightNumber("INVALID");

        assertThrows(
                FlightNotFoundException.class,
                () -> service.bookTicket(request)
        );
    }
}