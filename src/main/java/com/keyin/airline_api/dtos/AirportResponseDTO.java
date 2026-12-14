package com.keyin.airline_api.dtos;

public record AirportResponseDTO(
        Long id,
        String name,
        String code,
        String country,
        String city
) {}
