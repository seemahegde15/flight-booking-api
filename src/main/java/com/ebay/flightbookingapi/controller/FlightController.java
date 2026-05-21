package com.ebay.flightbookingapi.controller;

import com.ebay.flightbookingapi.dto.BookingRequest;
import com.ebay.flightbookingapi.dto.CreateFlightRequest;
import com.ebay.flightbookingapi.model.Booking;
import com.ebay.flightbookingapi.model.Flight;
import com.ebay.flightbookingapi.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping("/flights")
    @ResponseStatus(HttpStatus.CREATED)
    public Flight createFlight(
            @Valid @RequestBody CreateFlightRequest request) {

        return service.createFlight(request);
    }

    @PostMapping("/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public Booking bookTicket(
            @Valid @RequestBody BookingRequest request) {

        return service.bookTicket(request);
    }
}