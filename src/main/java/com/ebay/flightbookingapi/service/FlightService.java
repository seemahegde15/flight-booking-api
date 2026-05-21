package com.ebay.flightbookingapi.service;

import com.ebay.flightbookingapi.dto.BookingRequest;
import com.ebay.flightbookingapi.dto.CreateFlightRequest;
import com.ebay.flightbookingapi.exception.DuplicateFlightException;
import com.ebay.flightbookingapi.exception.FlightNotFoundException;
import com.ebay.flightbookingapi.exception.NoSeatsAvailableException;
import com.ebay.flightbookingapi.model.Booking;
import com.ebay.flightbookingapi.model.Flight;
import com.ebay.flightbookingapi.repository.FlightRepository;
import org.springframework.stereotype.Service;



@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public Flight createFlight(CreateFlightRequest request) {

        Flight flight = new Flight(
                request.getFlightNumber(),
                request.getTotalSeats()
        );
if (repository.findByFlightNumber(
        request.getFlightNumber()) != null) {

    throw new DuplicateFlightException(
            "Flight already exists");
}
        repository.save(flight);

        return flight;
    }

    public synchronized Booking bookTicket(BookingRequest request) {

        Flight flight =
                repository.findByFlightNumber(request.getFlightNumber());

        if (flight == null) {
        throw new FlightNotFoundException(
        "Flight not found");   
         }

        if (flight.getAvailableSeats() <= 0) {
        throw new NoSeatsAvailableException(
        "No seats available");        
    }

        flight.setAvailableSeats(
                flight.getAvailableSeats() - 1
        );

        return new Booking(
                request.getPassengerName(),
                request.getFlightNumber()
        );
    }
}