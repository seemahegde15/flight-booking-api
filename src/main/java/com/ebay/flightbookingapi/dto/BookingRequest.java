package com.ebay.flightbookingapi.dto;

import jakarta.validation.constraints.NotBlank;

public class BookingRequest {

    @NotBlank
    private String passengerName;

    @NotBlank
    private String flightNumber;

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
}