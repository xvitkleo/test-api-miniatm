package com.airline.miniatm.service;

import com.airline.miniatm.dto.CreateFlightRequest;
import com.airline.miniatm.dto.FlightResponse;
import com.airline.miniatm.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public FlightResponse createFlight(CreateFlightRequest request) {

        Map<String, Object> result =
                repository.createFlight(request);

        Long flightId =
                ((Number) result.get("P_FLIGHT_ID")).longValue();

        String message =
                (String) result.get("P_MESSAGE");

        return new FlightResponse(flightId, message);
    }
}