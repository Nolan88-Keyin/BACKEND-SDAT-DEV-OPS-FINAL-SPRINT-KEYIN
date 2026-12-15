package com.keyin.airline_api.dtos;

import com.keyin.airline_api.models.GateStatus;

public record GateResponseDTO(
        Long id,
        String gateNumber,
        String terminal,
        GateStatus status,
        Long airportId,
        String airportCode
) {}
