package com.keyin.airline_api.controllers;

import com.keyin.airline_api.dtos.AirportRequestDTO;
import com.keyin.airline_api.dtos.AirportResponseDTO;
import com.keyin.airline_api.service.AirportService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService) {
        this.airportService = airportService;
    }

    @GetMapping
    public Page<AirportResponseDTO> getAllAirports(Pageable pageable) {
        return airportService.getAllAirports(pageable);
    }

    @GetMapping("/{id}")
    public AirportResponseDTO getAirportById(@PathVariable Long id) {
        return airportService.getAirportById(id);
    }

    @PostMapping
    public ResponseEntity<AirportResponseDTO> createAirport(@Valid @RequestBody AirportRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(airportService.createAirport(request));
    }

    @PutMapping("/{id}")
    public AirportResponseDTO updateAirport(@PathVariable Long id, @Valid @RequestBody AirportRequestDTO request) {
        return airportService.updateAirport(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirport(@PathVariable Long id) {
        airportService.deleteAirport(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFound(EntityNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }
}
