package com.flightbooking.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.Dao.BookingDao;
import com.flightbooking.Dao.FlightDao;
import com.flightbooking.Dao.PassangerDao;
import com.flightbooking.Dao.PaymentDao;
import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.BookingEntity;
import com.flightbooking.Entity.FlightEntity;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Exception.BookingNotFoundException;
import com.flightbooking.Exception.FlightNotFoundException;
import com.flightbooking.Exception.PassangerNotFoundException;
import com.flightbooking.Exception.PaymentNotFoundException;
@Service
public class BookingService {
	@Autowired
	private BookingDao bookingDao;
	@Autowired
	private FlightDao flightDao;
	@Autowired
	private PaymentDao paymentDao;
	@Autowired
	private PassangerDao passangerDao;
	

	public ResponseEntity<ResponseStrucure<BookingEntity>> createBooking(Integer flight_id, BookingEntity booking) {
		Optional< FlightEntity> opt = flightDao.getFlightById(flight_id);
		if(!opt.isEmpty()) {
			 FlightEntity flight = opt.get();
				booking.setFlight(flight);
		}
		else {
			throw new FlightNotFoundException("flight id not found"+flight_id);
		}
		//to check passenger is added or not
		if(booking.getPassanger()!=null) {
			for(PassangerEntity passanger : booking.getPassanger()) {
				   passanger.setBooking(booking);
			}
		}
		else {
			throw new PassangerNotFoundException("please enter the passanger details");
		}
		//multiple amt
		Integer passangerCount=booking.getPassanger().size();
		Double totalPrice=opt.get().getPrice()*passangerCount;
		//to checck the payment is added or not
		if(booking.getPayment()!=null) {
			booking.getPayment().setAmount(totalPrice);
			booking.getPayment().setBooking(booking);
		}
		else {
			throw new PaymentNotFoundException("please enter the payment details");
		}
		//save
		ResponseStrucure<BookingEntity> response=new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("booking created successfully");
		BookingEntity savedBooking = bookingDao.creatingBooking(booking);
		response.setData(savedBooking);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	//find all booking 
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getAllBooking(){
		List<BookingEntity> opt=bookingDao.getAllBooking();
		if(!opt.isEmpty()) {
			ResponseStrucure<List<BookingEntity>> response = new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("all booking record feached successffully");
			response.setData(opt);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new BookingNotFoundException("booking not found");
		}
	}
	//findById
	public ResponseEntity<ResponseStrucure<BookingEntity>> getBookingById(Integer id){
		Optional<BookingEntity> opt=bookingDao.getBookingById(id);
		if(!opt.isEmpty()) {
			ResponseStrucure<BookingEntity> response = new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("get the id");
			response.setData(opt.get());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new BookingNotFoundException("booking id not found");
		}
	}
	//find by flight id
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getBookingByFlightid(Integer flight_id){
		List<BookingEntity> booking=bookingDao.getBookingByFlightid(flight_id);
		if(!booking.isEmpty()) {
			ResponseStrucure<List<BookingEntity>> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("feached successfully");
			response.setData(booking);
			return new ResponseEntity<>(response , HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("flight id not found");
		}
	}
//find by date
	public ResponseEntity<ResponseStrucure<BookingEntity>> getBookingBydate(LocalDate bookingDate){
		List<BookingEntity> booking= bookingDao.getBookingBydate(bookingDate);
		
		if(!booking.isEmpty()) {
			ResponseStrucure<List<BookingEntity>> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("feached by date");
			response.setData(booking);
			
			return new ResponseEntity<>( HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("flight not found");
		}
	}
	//find by status
	public ResponseEntity<ResponseStrucure<List<BookingEntity>>> getBookingByStatus(Boolean status){
		List<BookingEntity> booking = bookingDao.getBookingByStatus(status);
		if(!booking.isEmpty()) {
			ResponseStrucure<List<BookingEntity>> responce= new ResponseStrucure<>();
			responce.setStatusCode(HttpStatus.OK.value());
			responce.setMessage("got by status");
			responce.setData(booking);
			return new ResponseEntity<ResponseStrucure<List<BookingEntity>>>(responce, HttpStatus.OK);
		}
		else {
			throw new BookingNotFoundException("booking not found");
		}
	}
	//getpassengerbyid
	public ResponseEntity<ResponseStrucure<List<PassangerEntity>>> getPassengerById (Integer id){
		List<PassangerEntity>passenger=bookingDao.getPassengerByBookingId(id);
		if(!passenger.isEmpty()) {
			ResponseStrucure<List<PassangerEntity>> response=new ResponseStrucure<List<PassangerEntity>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("fetched passenger record by Booking id");
			response.setData(passenger);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			throw new BookingNotFoundException("passengers not found");
		}
	}

		public ResponseEntity<ResponseStrucure<PaymentEntity>>getPaymentByid(Integer id){
			PaymentEntity payment=bookingDao.getPaymentByBookingId(id);
			if(payment!=null) {
				ResponseStrucure<PaymentEntity> response=new ResponseStrucure<PaymentEntity>();
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("fetched payment record by Booking id");
				response.setData(payment);
				return new ResponseEntity<>(response,HttpStatus.OK);
			}else {
				throw new BookingNotFoundException("payment record by booking id not found");
			}
		}
	
	public ResponseEntity<ResponseStrucure<BookingEntity>> updateStatus(BookingEntity id, Boolean status){
		BookingEntity booking = bookingDao.save(id);
		if(booking!=null) {
		booking.setStatus(status);
		bookingDao.save(booking);
		ResponseStrucure<BookingEntity> response= new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("status updated successfully");
		response.setData(booking);
		return new ResponseEntity<>(response , HttpStatus.OK);
		}
		else {
			throw new BookingNotFoundException("boooking not found check it again");
		}
	}
	
	public ResponseEntity<ResponseStrucure<String>> deleteBooking(Integer id){
		Optional<BookingEntity> opt = bookingDao.getBookingById(id);
		if(opt.isPresent()) {
			bookingDao.deleteBooking(id);
			ResponseStrucure<String> response=new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("booking deleted successffully");
			response.setData("booking id"+ id+"deleted");
			return new ResponseEntity<> (response, HttpStatus.OK);
		}
		else {
			throw new BookingNotFoundException("please enter a valid id");
		}
	}
	
	public ResponseEntity<ResponseStrucure<Page<BookingEntity>>> getByPaginationAndSorting(Integer pageNumber , Integer pageSize,String field){
		ResponseStrucure<Page<BookingEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("feached by pagination and sorting");
		response.setData(bookingDao.getByPaginationAndSorting(pageNumber, pageSize, field));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}