package com.airline.miniatm.dto;

import lombok.Data;

@Data
public class FlightResponse {

    private Long flightId;
    private String message;

    public FlightResponse() {
    }

    public FlightResponse(Long flightId, String message) {
        this.flightId = flightId;
        this.message = message;
    }
}