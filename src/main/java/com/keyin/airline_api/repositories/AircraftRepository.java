package com.keyin.airline_api.repositories;

import com.keyin.airline_api.models.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
}
