package com.keyin.airline_api.service;

import com.keyin.airline_api.models.Airline;
import com.keyin.airline_api.repositories.AirlineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AirlineService {

    @Autowired
    private AirlineRepository airlineRepository;

    public String saveAirline (Airline airline) {
        airlineRepository.save(airline);
        return "Airline saved successfully";
    }

    public Optional<Airline> getAirlineById(Long airlineId) {
        return airlineRepository.findById(airlineId);
    }

    public Optional<Airline> updateAirline(Long id, Airline details) {
        return airlineRepository.findById(id).map(airline -> {
            airline.setName(details.getName());
            airline.setAirlineCode(details.getAirlineCode());
            return airlineRepository.save(airline);
        });
    }

    public Iterable<Airline> getAllAirlines() {
        return airlineRepository.findAll();
    }

    public void deleteAirline(Long id) {
        airlineRepository.deleteById(id);
    }

    public Iterable<Airline> findByName(String name) {
        return airlineRepository.findAirlineByName(name);
    }
}
