package com.flightbooking.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Entity.PaymentMoodEnum;
import com.flightbooking.Repository.PaymentRepository;

@Repository
public class PaymentDao {
	@Autowired
	private PaymentRepository paymentRepository;
	
	public PaymentEntity recordpayment(PaymentEntity payment) {
		return paymentRepository.save(payment);
	}
	
	public List<PaymentEntity> getAllPayment(){
		return paymentRepository.findAll();
	}
	
	public Optional<PaymentEntity> findById(Integer id){
		return paymentRepository.findById(id);
	}
	
	public List<PaymentEntity> findByStatus(Boolean status){
		return paymentRepository.findByStatus(status);
	}
	
	public List<PaymentEntity> getPaymentGreaterThanValue(Double amount){
		return paymentRepository.findByAmountGreaterThan(amount);
	}
	
	public List<PaymentEntity> findByMoodOfTransaction(PaymentMoodEnum paymentMood){
		return paymentRepository.findBypaymentMood(paymentMood);
	}
	
	public PaymentEntity save(PaymentEntity payment) {
		return paymentRepository.save(payment);
	}
//	public Optional<PaymentEntity> save(Integer id) {
//		return paymentRepository.findById(id);
//	}
	
	public Page<PaymentEntity> getPaymentByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		return paymentRepository.findAll(PageRequest.of(pageNumber,pageSize,Sort.by(field).ascending()));
	}
}






