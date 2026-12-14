package com.keyin.airline_api.controllers;

import com.keyin.airline_api.service.AirportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    @Autowired
    private AirportService airportService;

    @GetMapping
    public void getAllAirports() {
    }

    @GetMapping("/{id}")
    public void getAirportById(@PathVariable Long id) {
    }

    @PostMapping
    public void createAirport() {
    }

    @PutMapping("/{id}")
    public void updateAirport(@PathVariable Long id) {
    }

    @DeleteMapping("/{id}")
    public void deleteAirport(@PathVariable Long id) {
    }
}
