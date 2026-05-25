package com.airline.miniatm.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlightDetailResponse {

    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String aircraft;
    private String status;
}