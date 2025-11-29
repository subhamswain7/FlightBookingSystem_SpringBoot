package com.flightbooking.Entity;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class FlightEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  	private Integer id; //Primary key
	private String airline;
	private String source ;
	private String destination;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime bookingTime;
	private LocalTime airTime;
	@Column ()
	private Integer sitNumber;
	private Double price;
	
	@OneToMany(mappedBy = "flight" ,cascade = CascadeType.ALL)
	@JsonIgnore
	private List<BookingEntity> booking;
}























//@OneToMany(mappedBy = "flight", cascade = CascadeType.ALL)
//private List<BookingEntity> booking;
//