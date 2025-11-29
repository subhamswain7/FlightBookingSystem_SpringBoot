package com.flightbooking.Controller1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Service.FlightService;
import com.flightbooking.Service.PaymentService;

@RestController
@RequestMapping("/flight")
public class FlightController {
	@Autowired
	private FlightService flightService;
	
	@PostMapping("/addFlight")
	public ResponseEntity<ResponseStrucure<FlightEntity>> addFlight(@RequestBody FlightEntity flight){
		return flightService.addFlight(flight);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStrucure<List<FlightEntity>>> getAllFlight(){
		return flightService.getAllFlight();
	}
	
	@GetMapping("/getByid/{id}")
	public ResponseEntity<ResponseStrucure<FlightEntity>> getById(@PathVariable Integer id){
		return flightService.getById(id);
	}
	
	@GetMapping("/{source}/{destination}")
	public ResponseEntity<ResponseStrucure<FlightEntity>> getBySourceAndDestination(
						@PathVariable String source,@PathVariable String destination) {
			return flightService.findBySourceAndDestination(source, destination);
	}
	
	@GetMapping("/{airline}")
	public ResponseEntity<ResponseStrucure<FlightEntity>> findByAirline(@PathVariable String airline){
		return flightService.findByAirline(airline);
	}

	@PutMapping
	public ResponseEntity<ResponseStrucure<FlightEntity>> findById(@RequestBody FlightEntity flight){
		return flightService.updateFlight(flight);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStrucure<FlightEntity>> deleteFlight(@PathVariable FlightEntity id){
		return flightService.deleteFlight(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStrucure<Page<FlightEntity>>> getFlightByPagination(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return flightService.getFlightByPagination(pageNumber, pageSize, field);
	}
}










