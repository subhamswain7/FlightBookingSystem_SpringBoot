package com.flightbooking.Repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.flightbooking.Entity.FlightEntity;

public interface FlightRepository extends JpaRepository<FlightEntity, Integer>{

	Optional<FlightEntity> findBySourceAndDestination(String source, String destination);
	Optional<FlightEntity> findByAirline(String airline);
}
