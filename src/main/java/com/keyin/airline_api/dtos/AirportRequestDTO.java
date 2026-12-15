package com.keyin.airline_api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AirportRequestDTO(

        @NotBlank(message = "Airport name is required")
        String name,

        @NotBlank(message = "Airport code is required")
        @Size(min = 3, max = 3)
        String code,

        @NotBlank(message = "Country is required")
        String country,

        @NotBlank(message = "City is required")
        String city

) {}