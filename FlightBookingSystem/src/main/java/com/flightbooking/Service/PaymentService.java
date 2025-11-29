package com.flightbooking.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.Dao.PaymentDao;
import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Entity.PaymentMoodEnum;
import com.flightbooking.Exception.FlightNotFoundException;
import com.flightbooking.Exception.PaymentNotFoundException;

@Service
public class PaymentService {
	@Autowired
	private PaymentDao paymentdao;
	
	public ResponseEntity<ResponseStrucure<PaymentEntity>> recordPayment(PaymentEntity payment){
		ResponseStrucure<PaymentEntity> response=new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("payment rcord saved successfully");
		response.setData(paymentdao.recordpayment(payment));
		 return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity< ResponseStrucure<List<PaymentEntity>>> getAllPayment(){
		List<PaymentEntity> list = paymentdao.getAllPayment();
		if(!list.isEmpty()) {
		ResponseStrucure<List<PaymentEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("all record fetched");
		response.setData(list);
		return new ResponseEntity<>(response, HttpStatus.OK);
		}
	else {
		throw new PaymentNotFoundException("payment not found");
		}
	}
	
	public ResponseEntity<ResponseStrucure<PaymentEntity>> findById(Integer id){
		Optional<PaymentEntity> opt= paymentdao.findById(id);
		if(opt.isPresent()) {
			ResponseStrucure<PaymentEntity> response= new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("fetched by id");
			response.setData(opt.get());
			return new ResponseEntity<>(response , HttpStatus.OK);
		}
		else {
			throw new FlightNotFoundException("payment not found");
		}
	}
	
	public ResponseEntity< ResponseStrucure<List<PaymentEntity>>> findByStatus(Boolean status){
		List<PaymentEntity> list = paymentdao.findByStatus(status);
		if(!list.isEmpty()) {
		ResponseStrucure<List<PaymentEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("data fetched based on status");
		response.setData(list);
		return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new PaymentNotFoundException("payment not found");
		}
	}
	
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> findByAmountGreaterThan(Double amount){
		List<PaymentEntity> list = paymentdao.getPaymentGreaterThanValue(amount);
		if(!list.isEmpty()) {
		ResponseStrucure<List<PaymentEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("payment got >value");
		response.setData(list);
		return new ResponseEntity<>(response, HttpStatus.OK);
		}
		else {
			throw new PaymentNotFoundException("payment not found");
		}
	}
	
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> findByMoodOfTransaction(PaymentMoodEnum paymentMood){
		List<PaymentEntity> list = paymentdao.findByMoodOfTransaction(paymentMood);
		if(!list.isEmpty()) {
		ResponseStrucure<List<PaymentEntity>> response = new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("get detalis based on mood of transaction");
		response.setData(list);
		return new ResponseEntity<>(response , HttpStatus.OK);
		}
		else {
			throw new PaymentNotFoundException("payment not found");
		}
	}
	
	public ResponseEntity< ResponseStrucure<PaymentEntity>> updateStatus(PaymentEntity id, Boolean status){
		PaymentEntity payment = paymentdao.save(id);
		//if(payment!=null) {
		payment.setStatus(status);
		 paymentdao.save(payment);
		 ResponseStrucure<PaymentEntity> response= new ResponseStrucure<>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("fetched payment by id");
			response.setData(payment);
			return new ResponseEntity<>(response, HttpStatus.OK);
		//}
//		else {
//			throw new PaymentNotFoundException("payment not found");
//		}
	}//not working in -ve condition
	
	public ResponseEntity<ResponseStrucure<Page<PaymentEntity>>> getPaymentByPaginationAndSorting(Integer pageNumber ,Integer pageSize, String field){
		ResponseStrucure<Page<PaymentEntity>> response= new ResponseStrucure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("feached by pagination and sorting");
		response.setData(paymentdao.getPaymentByPaginationAndSorting(pageNumber, pageSize, field));
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
 }





