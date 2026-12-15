package com.keyin.airline_api.service;

import com.keyin.airline_api.dtos.GateRequestDTO;
import com.keyin.airline_api.dtos.GateResponseDTO;
import com.keyin.airline_api.models.Airport;
import com.keyin.airline_api.models.Gate;
import com.keyin.airline_api.repositories.AirportRepository;
import com.keyin.airline_api.repositories.GateRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class GateService {

    private final GateRepository gateRepository;
    private final AirportRepository airportRepository;

    public GateService(GateRepository gateRepository, AirportRepository airportRepository) {
        this.gateRepository = gateRepository;
        this.airportRepository = airportRepository;
    }

    public GateResponseDTO getGateById(Long id) {
        return convertToDTO(findGateById(id));
    }

    public Page<GateResponseDTO> getAllGates(Pageable pageable) {
        return gateRepository.findAll(pageable).map(this::convertToDTO);
    }

    public List<GateResponseDTO> getGatesByAirportId(Long airportId) {
        return gateRepository.findByAirport_Id(airportId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional
    public GateResponseDTO createGate(GateRequestDTO request) {
        Gate gate = new Gate();
        updateFields(gate, request);
        return convertToDTO(gateRepository.save(gate));
    }

    @Transactional
    public GateResponseDTO updateGate(Long id, GateRequestDTO request) {
        Gate gate = findGateById(id);
        updateFields(gate, request);
        return convertToDTO(gateRepository.save(gate));
    }

    @Transactional
    public void deleteGate(Long id) {
        gateRepository.delete(findGateById(id));
    }

    private Gate findGateById(Long id) {
        return gateRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Gate not found: " + id));
    }

    private void updateFields(Gate gate, GateRequestDTO request) {
        Airport airport = airportRepository.findById(request.airportId())
                .orElseThrow(() -> new EntityNotFoundException("Airport not found: " + request.airportId()));

        gate.setGateNumber(request.gateNumber());
        gate.setTerminal(request.terminal());
        gate.setStatus(request.status());
        gate.setAirport(airport);
    }

    private GateResponseDTO convertToDTO(Gate gate) {
        Airport airport = gate.getAirport();
        if (airport == null) {
            throw new IllegalStateException("Gate has no airport: " + gate.getId());
        }
        return new GateResponseDTO(
                gate.getId(),
                gate.getGateNumber(),
                gate.getTerminal(),
                gate.getStatus(),
                airport.getId(),
                airport.getCode()
        );
    }
}