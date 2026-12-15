package com.keyin.airline_api.repositories;

import com.keyin.airline_api.models.Gate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GateRepository extends JpaRepository<Gate, Long> {
    List<Gate> findByAirport_Id(Long airportId);
}