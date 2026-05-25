package com.airline.miniatm.repository;

import com.airline.miniatm.dto.CreateFlightRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class FlightRepository {

    private final JdbcTemplate jdbcTemplate;

    public FlightRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Map<String, Object> createFlight(CreateFlightRequest request) {

        SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("PKG_FLIGHT")
                .withProcedureName("CREATE_FLIGHT");

        Map<String, Object> params = new HashMap<>();

        params.put("P_FLIGHT_NUMBER", request.getFlightNumber());
        params.put("P_DESTINATION_AIRPORT_ID", request.getDestinationAirportId());
        params.put("P_DEPARTURE_TIME", request.getDepartureTime());
        params.put("P_AIRCRAFT_ID", request.getAircraftId());

        return jdbcCall.execute(params);
    }
}