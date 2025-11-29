package com.flightbooking.Service;

import java.security.PublicKey;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.Dao.PassangerDao;
import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Exception.FlightNotFoundException;
import com.flightbooking.Exception.PassangerNotFoundException;

@Service
public class PassangerService {
	@Autowired
	private PassangerDao passangerDao;
	
	public ResponseEntity<ResponseStrucure<PassangerEntity>> addPassanger(PassangerEntity passanger){
		ResponseStrucure<PassangerEntity> response=new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("passanger addes successfully");
		response.setData(passangerDao.addPassanger(passanger));
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStrucure<List<PassangerEntity>>> getAllpassenger(){
		List<PassangerEntity> list=passangerDao.getAllPassenger();
		if(!list.isEmpty()) {
		ResponseStrucure<List<PassangerEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("passanger featched successfully");
		response.setData(list);
		return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new PassangerNotFoundException("please enter the passenger details");
		}
	}
	
	//find by id
	public ResponseEntity<ResponseStrucure<PassangerEntity>> findById(Integer id){
		Optional<PassangerEntity> opt= passangerDao.findById(id);
		if(opt.isPresent()) {
			ResponseStrucure<PassangerEntity> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("fetched id");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStrucure<PassangerEntity>>(response, HttpStatus.OK);
		}
		else {
			throw new PassangerNotFoundException("passenger not found");
		}
	}
	
	public ResponseEntity<ResponseStrucure<PassangerEntity>> updatePassanger(PassangerEntity id){
		if(id.getId()==null) {
			throw new FlightNotFoundException("passanger not found");
		}
		Optional<PassangerEntity> opt = passangerDao.updatePassanger(id.getId());
		if(!opt.isEmpty()) {
			ResponseStrucure<PassangerEntity> response = new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("passanger Record updated");
			response.setData(passangerDao.addPassanger(id));
			return new ResponseEntity<>(response,HttpStatus.OK);
		}
		else {
			throw new PassangerNotFoundException("passenger not found please enter the valid id");
		}
	}
	
	public ResponseEntity< ResponseStrucure<PassangerEntity>> findBycontactNumber(Long contactNumber){
		Optional<PassangerEntity> opt = passangerDao.findBycontactNumber(contactNumber);
		if(opt.isPresent()) {
			ResponseStrucure<PassangerEntity> response =  new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("fetch passenger by contact number");
			response.setData(opt.get());
			return new ResponseEntity<>(response , HttpStatus.OK);
		}
		else {
			throw new PassangerNotFoundException("passanger not found check the contact number");
		}
		
	}
	
	public ResponseEntity<ResponseStrucure<Page<PassangerEntity>>> getpassangerByPaginationAndSorting(Integer pageNumber, Integer pageSize,String field){
		ResponseStrucure<Page<PassangerEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("feached by pagination and sorting");
		response.setData(passangerDao.getpassangerByPaginationAndSorting(pageNumber, pageSize, field));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}






