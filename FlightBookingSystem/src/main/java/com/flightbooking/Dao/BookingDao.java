package com.flightbooking.Dao;

import java.security.PublicKey;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.BookingEntity;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Repository.BookingRepository;
import com.flightbooking.Service.BookingService;

@Repository
public class BookingDao {
 
	@Autowired BookingRepository bookingRepository;
	
	public BookingEntity creatingBooking(BookingEntity booking) {
		return bookingRepository.save(booking);
	}
	
	public List<BookingEntity> getAllBooking() {
		return bookingRepository.findAll();
	}
	
	public Optional<BookingEntity> getBookingById(Integer id) {
		return bookingRepository.findById(id);
	}
	////
	public List<BookingEntity> getBookingByFlightid(Integer flight_id){
		return bookingRepository.findByFlightId(flight_id);
	}
	
	public List<BookingEntity> getBookingBydate(LocalDate bookingDate){
		return bookingRepository.findByBookingDate(bookingDate);
	}
	public List<BookingEntity> getBookingByStatus(Boolean status){
		return bookingRepository.findByStatus(status);
	}

	public List<PassangerEntity>getPassengerByBookingId(Integer id){
		return bookingRepository.getPassangersByid(id);
	}
	
	public PaymentEntity getPaymentByBookingId(Integer id){
		return bookingRepository.getPaymentByid(id);
	}
	
	public BookingEntity save(BookingEntity booking) {
		return bookingRepository.save(booking);
	}
	
	public void deleteBooking(Integer id) {
		 bookingRepository.deleteById(id);
	}
	public Page<BookingEntity> getByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		return bookingRepository.findAll(PageRequest.of(pageNumber,pageSize, Sort.by(field).ascending()));
	}

}