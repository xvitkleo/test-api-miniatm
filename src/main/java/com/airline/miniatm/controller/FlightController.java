package com.airline.miniatm.controller;

import com.airline.miniatm.dto.CreateFlightRequest;
import com.airline.miniatm.dto.FlightResponse;
import com.airline.miniatm.service.FlightService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping
    public FlightResponse createFlight(
            @RequestBody CreateFlightRequest request
    ) {
        return service.createFlight(request);
    }
}