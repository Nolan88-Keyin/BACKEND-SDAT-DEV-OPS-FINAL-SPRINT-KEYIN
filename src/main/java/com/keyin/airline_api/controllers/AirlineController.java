package com.keyin.airline_api.controllers;

import com.keyin.airline_api.models.Airline;
import com.keyin.airline_api.service.AirlineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/airlines")
public class AirlineController {

    @Autowired
    private AirlineService airlineService;

    @PostMapping()
    public ResponseEntity<String> saveNewAirline(@RequestBody Airline airline) {
        return ResponseEntity.ok(airlineService.saveAirline(airline));
    }

    @GetMapping("/getAllAirlines")
    public ResponseEntity<Iterable<Airline>> getAllAirlines() {
        return ResponseEntity.ok(airlineService.getAllAirlines());
    }

    @GetMapping("/{airlineId}")
    public ResponseEntity<Airline> getAirlineById(@PathVariable Long airlineId) {
        return ResponseEntity.ok(airlineService.getAirlineById(airlineId).orElseThrow());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Airline> updateAirline(@PathVariable Long id, @RequestBody Airline airline) {
        return airlineService.updateAirline(id, airline)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteAirline(@PathVariable Long id) {
        airlineService.deleteAirline(id);
        return ResponseEntity.ok("Airline deleted successfully");
    }

    @GetMapping("/searchByName/{name}")
    public ResponseEntity<Iterable<Airline>> get(@PathVariable String name) {
        return ResponseEntity.ok(airlineService.findByName(name));
    }
}
