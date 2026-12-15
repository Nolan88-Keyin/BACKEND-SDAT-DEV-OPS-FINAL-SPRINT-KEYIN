package com.keyin.airline_api.service;

import com.keyin.airline_api.dtos.AirportRequestDTO;
import com.keyin.airline_api.dtos.AirportResponseDTO;
import com.keyin.airline_api.models.Airport;
import com.keyin.airline_api.repositories.AirportRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AirportService {

    private final AirportRepository airportRepository;

    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    public AirportResponseDTO getAirportById(Long id) {
        return convertToDTO(findAirportById(id));
    }

    public Page<AirportResponseDTO> getAllAirports(Pageable pageable) {
        return airportRepository.findAll(pageable).map(this::convertToDTO);
    }

    public AirportResponseDTO createAirport(AirportRequestDTO request) {
        Airport airport = new Airport();
        updateFields(airport, request);
        return convertToDTO(airportRepository.save(airport));
    }

    public AirportResponseDTO updateAirport(Long id, AirportRequestDTO request) {
        Airport airport = findAirportById(id);
        updateFields(airport, request);
        return convertToDTO(airportRepository.save(airport));
    }

    public void deleteAirport(Long id) {
        airportRepository.delete(findAirportById(id));
    }

    private Airport findAirportById(Long id) {
        return airportRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Airport not found: " + id));
    }

    private void updateFields(Airport airport, AirportRequestDTO request) {
        airport.setName(request.name());
        airport.setCode(request.code());
        airport.setCountry(request.country());
        airport.setCity(request.city());
    }

    private AirportResponseDTO convertToDTO(Airport airport) {
        return new AirportResponseDTO(
                airport.getId(),
                airport.getName(),
                airport.getCode(),
                airport.getCountry(),
                airport.getCity()
        );
    }
}