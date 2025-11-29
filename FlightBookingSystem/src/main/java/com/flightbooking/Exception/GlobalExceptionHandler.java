package com.flightbooking.Exception;

import java.security.PublicKey;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.flightbooking.Dto.ResponseStrucure;
@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
	@ExceptionHandler( FlightNotFoundException.class)
	public ResponseEntity<ResponseStrucure<String>>  handleFNFE( FlightNotFoundException exception){
		ResponseStrucure<String> response=new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("Flight Not found");
		response.setData(exception.getMessage());
		return new ResponseEntity<ResponseStrucure<String>> (response, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BookingNotFoundException.class)
	public ResponseEntity<ResponseStrucure<String>> handleBNFE(BookingNotFoundException exception){
		ResponseStrucure<String> respone = new ResponseStrucure<>();
		respone.setStatusCode(HttpStatus.NOT_FOUND.value());
		respone.setMessage("booking not found");
		respone.setData(exception.getMessage());
		
		return new ResponseEntity<ResponseStrucure<String>>(respone, HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(PassangerNotFoundException.class)
	public ResponseEntity<ResponseStrucure<String>> handlePNFE(PassangerNotFoundException exception){
		ResponseStrucure<String> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("passanger record not found");
		response.setData(exception.getMessage());
		return new ResponseEntity<ResponseStrucure<String>>(response, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<ResponseStrucure<String>> handlePNFE(PaymentNotFoundException exception){
		ResponseStrucure<String> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage("payment record not found");
		response.setData(exception.getMessage());
		return new ResponseEntity<ResponseStrucure<String>>(response, HttpStatus.NOT_FOUND);
	}
}
