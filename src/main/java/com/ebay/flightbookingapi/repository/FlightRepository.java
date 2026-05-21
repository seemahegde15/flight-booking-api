package com.ebay.flightbookingapi.repository;

import com.ebay.flightbookingapi.model.Flight;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class FlightRepository {

    private final Map<String, Flight> flights = new ConcurrentHashMap<>();

    public void save(Flight flight) {
        flights.put(flight.getFlightNumber(), flight);
    }

    public Flight findByFlightNumber(String flightNumber) {
        return flights.get(flightNumber);
    }
}