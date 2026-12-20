package com.keyin.airline_api.service;

import com.keyin.airline_api.models.Flight;
import com.keyin.airline_api.repositories.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id).orElse(null);
    }

    public Flight createFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    public Flight updateFlight(Long id, Flight flight) {
        if (flightRepository.existsById(id)) {
            flight.setId(id);
            return flightRepository.save(flight);
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found");
    }

    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }

    public List<Flight> getArrivals(Long airportId) {
        return flightRepository.findByArrivalAirport_Id(airportId);
    }

    public List<Flight> getDepartures(Long airportId) {
        return flightRepository.findByDepartureAirport_Id(airportId);
    }

    public List<Flight> getFlightsByAirportId(Long airportId) {
        return flightRepository.findByArrivalAirport_IdOrDepartureAirport_Id(airportId, airportId);
    }

    public Flight updateFlightStatus(Long id, String status) {
        Flight flight = flightRepository.findById(id).orElse(null);

        if (flight != null) {
            flight.setStatus(status);
            return flightRepository.save(flight);
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found");
    }
}
