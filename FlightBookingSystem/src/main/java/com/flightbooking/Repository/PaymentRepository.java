package com.flightbooking.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.Entity.PaymentEntity;
import com.flightbooking.Entity.PaymentMoodEnum;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Integer> {

	List<PaymentEntity> findByStatus(Boolean status);
	List<PaymentEntity> findByAmountGreaterThan(Double amount);
	List<PaymentEntity> findBypaymentMood(PaymentMoodEnum paymentMood);
	
}
