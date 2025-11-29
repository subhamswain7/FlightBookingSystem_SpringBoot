package com.flightbooking.Service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightbooking.Dao.FlightDao;
import com.flightbooking.Dao.PaymentDao;
import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Exception.FlightNotFoundException;
import com.flightbooking.Repository.FlightRepository;

//import jsp.springboot.entity.Book;

@Service
public class FlightService {
	@Autowired
	public FlightDao flightDao;
	@Autowired
	private FlightRepository flightRepository;
	
	//add flight
	public ResponseEntity<ResponseStrucure<FlightEntity>> addFlight(FlightEntity flight){
		ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("flight record added");
		response.setData(flightDao.addFlight(flight));
		return new ResponseEntity<ResponseStrucure<FlightEntity>>(response, HttpStatus.CREATED);
	}
	
	//fetch all flight details
	public ResponseEntity<ResponseStrucure<List<FlightEntity>>> getAllFlight(){
		List<FlightEntity> opt= flightDao.getAllFlight();
		if(!opt.isEmpty()) {
			ResponseStrucure<List<FlightEntity>> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("All record fetched successfully");
			response.setData(opt);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new  FlightNotFoundException("Flight not found");
		}
	}
	
	//fetch record by id
	public ResponseEntity<ResponseStrucure<FlightEntity>> getById(Integer id ){
		Optional<FlightEntity> opt= flightDao.getFlightById(id);
		if(opt.isPresent()) {
			ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("record got successfully by id");
			response.setData(opt.get());									//doubt why get()
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("flight not found");
		}
	}

	//fetch by source andd destination
	public ResponseEntity<ResponseStrucure<FlightEntity>> findBySourceAndDestination(String Source , String Destination){
		Optional<FlightEntity> opt=flightDao.findBySourceAndDestination(Source, Destination);
		if(opt.isPresent()) {
			ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Got the flight by source and destination");
			response.setData(opt.get());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("flight not found");
		}
	}
	//find by airline
	public ResponseEntity<ResponseStrucure<FlightEntity>> findByAirline(String airline){
		Optional<FlightEntity> opt=flightDao.findByAirline(airline);
		if(opt.isPresent()) {
			ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("got the airLine");
			response.setData(opt.get());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("airline not found");
		}
	}
	//updateFlight
	public ResponseEntity<ResponseStrucure<FlightEntity>> updateFlight(FlightEntity flight){
		if(flight.getId()==null) {
			throw new FlightNotFoundException("provide the id");
		}
		Optional<FlightEntity> opt= flightDao.getFlightById(flight.getId());		//doubt why this line
		if(!opt.isEmpty()) {
			ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("flight Record updated");
			response.setData(flightDao.addFlight(flight));
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("no record found");
		}
		
	}
	//delete Flight
	public ResponseEntity<ResponseStrucure<FlightEntity>> deleteFlight(FlightEntity flight){
		Optional<FlightEntity> opt=flightDao.getFlightById(flight.getId());
		if(opt.isPresent()) {
			ResponseStrucure<FlightEntity> response=new ResponseStrucure<>();
			flightRepository.delete(flight);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record deleted successfully");
			response.setData(flight);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("id not found");
		}
	}
	//pagable and sorting
	public ResponseEntity<ResponseStrucure<Page<FlightEntity>>> getFlightByPagination(Integer pageNumber , Integer pageSize,String field){
		ResponseStrucure<Page<FlightEntity>> response = new ResponseStrucure<Page<FlightEntity>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("feached by pagination and sorting");
		response.setData(flightDao.getFlightByPagination(pageNumber, pageSize, field));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
