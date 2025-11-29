package com.flightbooking.Controller1;
import java.util.List;

import javax.swing.text.StyledEditorKit.BoldAction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.Dto.ResponseStrucure;
import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Entity.PaymentMoodEnum;
import com.flightbooking.Service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<ResponseStrucure<PaymentEntity>> recordPayment(@RequestBody PaymentEntity payment){
		return paymentService.recordPayment(payment);
	}
	
	@GetMapping("/getallpyment")
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> getAllPayment(){
		return paymentService.getAllPayment();
	}
	
	@GetMapping("/findbyid/{id}")
	public ResponseEntity<ResponseStrucure<PaymentEntity>> findById(@PathVariable Integer id){
		return paymentService.findById(id);
	}
	
	@GetMapping("/findbystatus/{status}")
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> findById(@PathVariable Boolean status){
		return paymentService.findByStatus(status);
	}
	
	@GetMapping("/amount/{amount}")
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> findByGreaterThanValue(@PathVariable Double amount){
		return paymentService.findByAmountGreaterThan(amount);
	}
	
	@GetMapping("/findbymood/{paymentMood}")
	public ResponseEntity<ResponseStrucure<List<PaymentEntity>>> findByMood(@PathVariable PaymentMoodEnum paymentMood){
		return paymentService.findByMoodOfTransaction(paymentMood);
	}
	
	@PutMapping("/paymentstatus/{id}")
	public ResponseEntity<ResponseStrucure<PaymentEntity>> updateStatus(
			@PathVariable PaymentEntity id,@RequestBody PaymentEntity paymentBody) {
	    return paymentService.updateStatus(id, paymentBody.getStatus());
	}
	
	@GetMapping("/pagination/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity< ResponseStrucure<Page<PaymentEntity>>> getPaymentByPaginationAndSorting(@PathVariable Integer pageNumber, @PathVariable Integer pageSize, @PathVariable String field){
		return paymentService.getPaymentByPaginationAndSorting(pageNumber, pageSize, field);
	}
 }






