package com.keyin.airline_api.repositories;

import com.keyin.airline_api.models.Airport;
import com.keyin.airline_api.models.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findByArrivalAirport_Id(Long airport_id);

    List<Flight> findByDepartureAirport_Id(Long airport_id);

    List<Flight> findByArrivalAirport_IdOrDepartureAirport_Id(Long airport_id, Long departure_airport_id);
}
