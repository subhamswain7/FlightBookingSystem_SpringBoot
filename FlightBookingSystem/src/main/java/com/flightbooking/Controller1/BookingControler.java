package com.flightbooking.Controller1;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.BookingEntity;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingControler {
	@Autowired
	private BookingService bookingService;
	
	//add
	@PostMapping("/create/{flight_id}")
	public ResponseEntity<ResponseStrucure<BookingEntity>> createbooking(
			@PathVariable Integer flight_id,
			@RequestBody BookingEntity booking){
		return bookingService.createBooking(flight_id, booking);
	}
	
	//get all record
	@GetMapping("/getall")
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getAllBooking(){
		return bookingService.getAllBooking();
	}
	
	//find by id
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<ResponseStrucure<BookingEntity>> getBookingById(@PathVariable Integer id){
		return bookingService.getBookingById(id);
	}
	
	//find by flightId
	@GetMapping("/findbyflightid/{flight_id}")
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getBookingByFlightid(@PathVariable Integer flight_id){
		return bookingService.getBookingByFlightid(flight_id);
	}
	
	//find by Date
	@GetMapping("/findbydate/{bookingDate}")
		public ResponseEntity<ResponseStrucure<BookingEntity>> getBookingBydate(@PathVariable LocalDate bookingDate){
		return bookingService.getBookingBydate(bookingDate);
	}
	
	//findby status
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getBookingByStatus(@PathVariable Boolean status){
		return bookingService.getBookingByStatus(status);
	}
	
	//allpassenger
	@GetMapping("/passenger/{id}")
	public ResponseEntity<ResponseStrucure<List<PassangerEntity>>>getPassengerByBookingId(@PathVariable Integer id){
		return bookingService.getPassengerById(id);
	}
	
	//all payment
	@GetMapping("/payment/{id}")
	public ResponseEntity<ResponseStrucure<PaymentEntity>>getPaymentById(@PathVariable Integer id){
		return bookingService.getPaymentByid(id);
	}
	
	@PutMapping("/bookingstatus/{id}")
	public ResponseEntity< ResponseStrucure<BookingEntity>> updateStatus(@PathVariable BookingEntity id ,
			@RequestBody BookingEntity booking){
		return bookingService.updateStatus(id, booking.getStatus());
	}
	
	@DeleteMapping("/deletebook/{id}")
	public ResponseEntity<ResponseStrucure<String>> deleteBooking(@PathVariable Integer id){
		return bookingService.deleteBooking(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStrucure<Page<BookingEntity>>> getFlightByPagination(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return bookingService.getByPaginationAndSorting(pageNumber, pageSize, field);
	}
}