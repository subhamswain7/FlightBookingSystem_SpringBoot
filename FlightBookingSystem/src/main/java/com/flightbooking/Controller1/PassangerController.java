package com.flightbooking.Controller1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Service.PassangerService;

@RestController
@RequestMapping("/passanger")
public class PassangerController {
	@Autowired
	private PassangerService passangerService;
	
	@PostMapping
	ResponseEntity<ResponseStrucure<PassangerEntity>> addPassanger(@RequestBody PassangerEntity passanger){
		 return passangerService.addPassanger(passanger);
	}
	
	@GetMapping("/allpassenger")
	ResponseEntity<ResponseStrucure<List<PassangerEntity>>> getAllPassenger(){
		return passangerService.getAllpassenger();
	}
	
	@GetMapping("/findbyid/{id}")
	public ResponseEntity<ResponseStrucure<PassangerEntity>> findById(@PathVariable Integer id){
		return passangerService.findById(id);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStrucure<PassangerEntity>> findById(@RequestBody PassangerEntity passanger){
		return passangerService.updatePassanger(passanger);
	}
	
	@GetMapping("/findbycontactnumber/{contactNumber}")
	public ResponseEntity< ResponseStrucure<PassangerEntity>> findBycontactNumber(@PathVariable Long contactNumber){
		return passangerService.findBycontactNumber(contactNumber);
	}//test not done
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStrucure<Page<PassangerEntity>>> getpassangerByPaginationAndSorting(@PathVariable Integer pageNumber, @PathVariable Integer pageSize,@PathVariable String field){
		return passangerService.getpassangerByPaginationAndSorting(pageNumber ,pageSize, field);
	}
}
