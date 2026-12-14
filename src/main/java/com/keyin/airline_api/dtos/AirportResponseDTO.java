package com.keyin.backend.airport.dto;

public record AirportResponseDTO(
        Long id,
        String name,
        String code,
        String country
) {}