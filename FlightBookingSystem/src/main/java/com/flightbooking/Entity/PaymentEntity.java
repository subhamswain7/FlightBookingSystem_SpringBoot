package com.flightbooking.Entity;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class PaymentEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private LocalDate paymentDate;
	private Double amount;
	@Enumerated(EnumType.STRING)
	private PaymentMoodEnum paymentMood;
	private Boolean status;
	
	@OneToOne
	@JoinColumn(name = "booking_id" ,referencedColumnName = "id")
	@JsonIgnore
	private BookingEntity booking;

}








//@OneToOne
//@JoinColumn(name = "booking_id", referencedColumnName = "id")
//private BookingEntity booking;