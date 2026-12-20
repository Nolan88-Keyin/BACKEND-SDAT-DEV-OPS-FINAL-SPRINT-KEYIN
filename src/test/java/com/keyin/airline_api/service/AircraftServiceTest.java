package com.keyin.airline_api.service;

import com.keyin.airline_api.models.Aircraft;
import com.keyin.airline_api.models.Airport;
import com.keyin.airline_api.repositories.AircraftRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AircraftServiceTest {

    @Mock
    private AircraftRepository aircraftRepository;

    @InjectMocks
    private AircraftService aircraftService;

    // Tests creating a new aircraft
    @Test
    public void testCreateAircraft() {
        Aircraft aircraft = new Aircraft();
        aircraft.setType("Boeing 737");
        aircraft.setAirlineName("WestJet");
        aircraft.setNumberOfPassengers(180);

        when(aircraftRepository.save(aircraft))
                .thenReturn(aircraft);

        Aircraft result = aircraftService.createAircraft(aircraft);

        assertEquals("Boeing 737", result.getType());
        assertEquals("WestJet", result.getAirlineName());
        assertEquals(180, result.getNumberOfPassengers());

        verify(aircraftRepository).save(aircraft);
    }

    // Tests retrieving all aircraft
    @Test
    public void testGetAllAircraft() {
        Aircraft aircraft = new Aircraft();
        aircraft.setType("Boeing 737");

        when(aircraftRepository.findAll())
                .thenReturn(List.of(aircraft));

        List<Aircraft> result = aircraftService.getAllAircraft();

        assertEquals(1, result.size());
        assertEquals("Boeing 737", result.get(0).getType());
    }

    // Tests finding an aircraft by its ID
    @Test
    public void testGetAircraftById() {
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setType("Boeing 737");

        when(aircraftRepository.findById(1L))
                .thenReturn(Optional.of(aircraft));

        Aircraft result = aircraftService.getAircraftById(1L);

        assertNotNull(result);
        assertEquals("Boeing 737", result.getType());
    }

    // Tests updating an existing aircraft
    @Test
    public void testUpdateAircraft() {
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);
        aircraft.setType("Boeing 737");

        Airport airport = new Airport();
        aircraft.setAirports(List.of(airport));

        Aircraft updatedAircraft = new Aircraft();
        updatedAircraft.setType("Airbus A320");
        updatedAircraft.setAirlineName("Air Canada");
        updatedAircraft.setNumberOfPassengers(150);

        when(aircraftRepository.findById(1L))
                .thenReturn(Optional.of(aircraft));

        when(aircraftRepository.save(aircraft))
                .thenReturn(aircraft);

        Aircraft result =
                aircraftService.updateAircraft(1L, updatedAircraft);

        assertEquals("Airbus A320", result.getType());
        assertEquals("Air Canada", result.getAirlineName());
        assertEquals(150, result.getNumberOfPassengers());
        assertEquals(1L, result.getId());
        assertEquals(List.of(airport), result.getAirports());
    }

    // Tests deleting an aircraft
    @Test
    public void testDeleteAircraft() {
        aircraftService.deleteAircraft(1L);

        verify(aircraftRepository).deleteById(1L);
    }

    // Tests finding an aircraft that does not exist
    @Test
    public void testAircraftNotFound() {
        when(aircraftRepository.findById(99L))
                .thenReturn(Optional.empty());

        Aircraft result = aircraftService.getAircraftById(99L);

        assertNull(result);
    }

    // Tests updating an aircraft that does not exist
    @Test
    public void testUpdateAircraftNotFound() {
        Aircraft aircraft = new Aircraft();

        when(aircraftRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> aircraftService.updateAircraft(99L, aircraft)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    // Tests retrieving airports connected to an aircraft
    @Test
    public void testGetAirportsByAircraftId() {
        Aircraft aircraft = new Aircraft();
        aircraft.setId(1L);

        Airport airport = new Airport();
        aircraft.setAirports(List.of(airport));

        when(aircraftRepository.findById(1L))
                .thenReturn(Optional.of(aircraft));

        List<Airport> result =
                aircraftService.getAirportsByAircraftId(1L);

        assertEquals(1, result.size());
        assertEquals(airport, result.get(0));
    }

    // Tests retrieving airports for a missing aircraft
    @Test
    public void testGetAirportsAircraftNotFound() {
        when(aircraftRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertNull(aircraftService.getAirportsByAircraftId(99L));
    }

    // Tests aircraft pagination
    @Test
    public void testGetAircraftPage() {
        Aircraft aircraft = new Aircraft();
        aircraft.setType("Boeing 737");

        Pageable pageable = PageRequest.of(0, 5);
        Page<Aircraft> page = new PageImpl<>(List.of(aircraft));

        when(aircraftRepository.findAll(pageable))
                .thenReturn(page);

        Page<Aircraft> result = aircraftService.getAircraft(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Boeing 737", result.getContent().get(0).getType());
    }
}
