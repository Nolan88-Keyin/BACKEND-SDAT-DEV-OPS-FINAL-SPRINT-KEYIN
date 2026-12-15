package com.keyin.airline_api.controllers;

import com.keyin.airline_api.dtos.GateRequestDTO;
import com.keyin.airline_api.dtos.GateResponseDTO;
import com.keyin.airline_api.service.GateService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/api/gates")
public class GateController {

    private final GateService gateService;

    public GateController(GateService gateService) {
        this.gateService = gateService;
    }

    @GetMapping
    public Page<GateResponseDTO> getAllGates(Pageable pageable) {
        return gateService.getAllGates(pageable);
    }

    @GetMapping("/{id}")
    public GateResponseDTO getGateById(@PathVariable Long id) {
        return gateService.getGateById(id);
    }

    @GetMapping("/airport/{airportId}")
    public List<GateResponseDTO> getGatesByAirportId(@PathVariable Long airportId) {
        return gateService.getGatesByAirportId(airportId);
    }

    @PostMapping
    public ResponseEntity<GateResponseDTO> createGate(@Valid @RequestBody GateRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gateService.createGate(request));
    }

    @PutMapping("/{id}")
    public GateResponseDTO updateGate(@PathVariable Long id, @Valid @RequestBody GateRequestDTO request) {
        return gateService.updateGate(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGate(@PathVariable Long id) {
        gateService.deleteGate(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFound(EntityNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
    }
}