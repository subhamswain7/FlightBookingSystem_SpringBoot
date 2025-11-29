package com.flightbooking.Dao;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.*;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Repository.FlightRepository;

@Repository
public class FlightDao {
	@Autowired
	private FlightRepository flightRepository;
	
	//add flight
	public FlightEntity addFlight(FlightEntity flight) {
		return  flightRepository.save(flight);
	}
	
	//getallFlight
	public List<FlightEntity> getAllFlight() {
		return flightRepository.findAll();
	}
	
	//getflightById
	public Optional<FlightEntity> getFlightById(Integer id){
		return flightRepository.findById(id);
	}
	
	//get flight by source and destination
	public Optional<FlightEntity> findBySourceAndDestination(String source, String destination) {
		return flightRepository.findBySourceAndDestination(source , destination);
	}
	
	//get flight by airline
	public Optional<FlightEntity> findByAirline(String airline){
		return flightRepository.findByAirline(airline);
	}
	
	//update Flight
	public Optional<FlightEntity> updateFlight(Integer id){
		return flightRepository.findById(id);
	}
	
	//delete flight
	public Optional<FlightEntity> deleteFlight(Integer id){
		return flightRepository.findById(id);
	}

	//Flights by pagination and sorting
	 public Page<FlightEntity> getFlightByPagination(Integer pageNumber , Integer pageSize,String field){
		 return flightRepository.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));
	 }
}




