package com.keyin.airline_api.controllers;

import com.keyin.airline_api.models.Flight;
import com.keyin.airline_api.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public Flight getFlightById(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }

    @PostMapping
    public Flight createFlight(@RequestBody Flight flight) {
        return flightService.createFlight(flight);
    }

    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable Long id, @RequestBody Flight flight) {
        return flightService.updateFlight(id, flight);
    }

    @DeleteMapping("/{id}")
    public void deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
    }

    @GetMapping("/arrivals/{airportId}")
    public List<Flight> getArrivals(@PathVariable Long airportId) {
        return flightService.getArrivals(airportId);
    }

    @GetMapping("/departures/{airportId}")
    public List<Flight> getDepartures(@PathVariable Long airportId) {
        return flightService.getDepartures(airportId);
    }

    @GetMapping("/airport/{airportId}")
    public List<Flight> getFlightsByAirport(@PathVariable Long airportId) {
        return flightService.getFlightsByAirportId(airportId);
    }

    @PutMapping("/{id}/status")
    public Flight updateFlightStatus(@PathVariable Long id, @RequestParam String status) {
        return flightService.updateFlightStatus(id, status);
    }

}
