package com.flightbooking.Entity;

import java.util.*;
import java.time.LocalDate;
import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class BookingEntity {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private Integer id;
	private LocalDate bookingDate;
	private Boolean status;
	
	@ManyToOne
	@JoinColumn(name = "flight_id")
	private FlightEntity flight;
	
	@OneToMany(mappedBy = "booking" ,cascade = CascadeType.ALL)
	private List<PassangerEntity> passanger;
	
	@OneToOne(mappedBy = "booking" , cascade = CascadeType.ALL)
	private PaymentEntity payment;
}












