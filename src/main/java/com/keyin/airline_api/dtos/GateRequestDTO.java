package com.keyin.airline_api.dtos;

import com.keyin.airline_api.models.GateStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GateRequestDTO(
        @NotBlank(message = "Gate number is required")
        String gateNumber,

        @NotBlank(message = "Terminal is required")
        String terminal,

        @NotNull(message = "Gate status is required")
        GateStatus status,

        @NotNull(message = "Airport ID is required")
        Long airportId
) {}
