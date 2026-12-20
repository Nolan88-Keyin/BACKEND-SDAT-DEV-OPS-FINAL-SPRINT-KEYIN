package com.keyin.airline_api.service;

import com.keyin.airline_api.models.Flight;
import com.keyin.airline_api.repositories.FlightRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FlightServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @InjectMocks
    private FlightService flightService;

    @Test
    public void testCreateFlight() {
        Flight flight = new Flight();
        flight.setFlightNumber("AC123");
        flight.setStatus("Scheduled");

        when(flightRepository.save(flight)).thenReturn(flight);

        Flight result = flightService.createFlight(flight);

        assertEquals("AC123", result.getFlightNumber());
        assertEquals("Scheduled", result.getStatus());
        verify(flightRepository).save(flight);
    }

    @Test
    public void testGetAllFlights() {
        Flight flight = new Flight();
        flight.setFlightNumber("AC123");

        when(flightRepository.findAll()).thenReturn(List.of(flight));

        List<Flight> result = flightService.getAllFlights();

        assertEquals(1, result.size());
        assertEquals("AC123", result.get(0).getFlightNumber());
    }

    @Test
    public void testGetFlightById() {
        Flight flight = new Flight();
        flight.setId(1L);
        flight.setFlightNumber("AC123");

        when(flightRepository.findById(1L))
                .thenReturn(Optional.of(flight));

        Flight result = flightService.getFlightById(1L);

        assertNotNull(result);
        assertEquals("AC123", result.getFlightNumber());
    }

    @Test
    public void testUpdateFlight() {
        Flight flight = new Flight();
        flight.setFlightNumber("AC123");
        flight.setStatus("Delayed");

        when(flightRepository.existsById(1L)).thenReturn(true);
        when(flightRepository.save(flight)).thenReturn(flight);

        Flight result = flightService.updateFlight(1L, flight);

        assertEquals(Long.valueOf(1L), result.getId());
        assertEquals("Delayed", result.getStatus());
        verify(flightRepository).save(flight);
    }

    @Test
    public void testDeleteFlight() {
        flightService.deleteFlight(1L);

        verify(flightRepository).deleteById(1L);
    }

    @Test
    public void testFlightNotFound() {
        when(flightRepository.findById(99L))
                .thenReturn(Optional.empty());

        Flight result = flightService.getFlightById(99L);

        assertNull(result);
    }

    @Test
    public void testUpdateFlightNotFound() {
        Flight flight = new Flight();

        when(flightRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> {
            flightService.updateFlight(99L, flight);
        });
    }
}
