package com.keyin.airline_api.service;

import com.keyin.airline_api.models.Airline;
import com.keyin.airline_api.repositories.AirlineRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AirlineServiceTest {

    @Mock
    private AirlineRepository airlineRepository;

    @InjectMocks
    private AirlineService airlineService;

    @Test
    public void testSaveAirline() {
        Airline airline = new Airline("Air Canada", "AC");

        String result = airlineService.saveAirline(airline);

        assertEquals("Airline saved successfully", result);
        verify(airlineRepository).save(airline);
    }

    @Test
    public void testGetAllAirlines() {
        Airline airline = new Airline("Air Canada", "AC");

        when(airlineRepository.findAll()).thenReturn(List.of(airline));

        Iterable<Airline> result = airlineService.getAllAirlines();

        assertIterableEquals(List.of(airline), result);
    }

    @Test
    public void testGetAirlineById() {
        Airline airline = new Airline("Air Canada", "AC");
        airline.setId(1L);

        when(airlineRepository.findById(1L)).thenReturn(Optional.of(airline));

        Optional<Airline> result = airlineService.getAirlineById(1L);

        assertTrue(result.isPresent());
        assertEquals("Air Canada", result.get().getName());
    }

    @Test
    public void testUpdateAirline() {
        Airline airline = new Airline("Air Canada", "AC");
        airline.setId(1L);

        Airline updatedAirline = new Airline("WestJet", "WS");

        when(airlineRepository.findById(1L)).thenReturn(Optional.of(airline));

        when(airlineRepository.save(airline)).thenReturn(airline);

        Optional<Airline> result = airlineService.updateAirline(1L, updatedAirline);

        assertTrue(result.isPresent());
        assertEquals("WestJet", result.get().getName());
        assertEquals("WS", result.get().getAirlineCode());
        assertEquals(1L, result.get().getId());
    }

    @Test
    public void testDeleteAirline() {
        airlineService.deleteAirline(1L);

        verify(airlineRepository).deleteById(1L);
    }

    @Test
    public void testFindByName() {
        Airline airline = new Airline("Air Canada", "AC");

        when(airlineRepository.findAirlineByName("Air Canada")).thenReturn(List.of(airline));

        Iterable<Airline> result = airlineService.findByName("Air Canada");

        assertIterableEquals(List.of(airline), result);
    }

    @Test
    public void testAirlineNotFound() {
        when(airlineRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Airline> result = airlineService.getAirlineById(99L);

        assertTrue(result.isEmpty());
    }

    @Test
    public void testUpdateAirlineNotFound() {
        Airline airline = new Airline("WestJet", "WS");

        when(airlineRepository.findById(99L)).thenReturn(Optional.empty());

        assertTrue(airlineService.updateAirline(99L, airline).isEmpty());
        verify(airlineRepository, never()).save(any(Airline.class));
    }
}
