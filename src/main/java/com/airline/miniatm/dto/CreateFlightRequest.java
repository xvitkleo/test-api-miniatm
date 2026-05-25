package com.airline.miniatm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateFlightRequest {

    private String flightNumber;
    private Long destinationAirportId;
    private LocalDateTime departureTime;
    private Long aircraftId;
}