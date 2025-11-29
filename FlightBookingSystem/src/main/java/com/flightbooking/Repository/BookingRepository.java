package com.flightbooking.Repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.flightbooking.Entity.BookingEntity;
import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Entity.PaymentEntity;

public interface BookingRepository extends JpaRepository<BookingEntity, Integer>{

	List<BookingEntity> findByFlightId(Integer flight_id);
	
	List<BookingEntity> findByBookingDate(LocalDate bookingDate);
	List<BookingEntity> findByStatus(Boolean status);
	
	@Query("SELECT b.passanger FROM BookingEntity b WHERE b.id = :id")
	List<PassangerEntity>getPassangersByid(@Param("id") Integer id);
	
	@Query("select b.payment from BookingEntity b where b.id=:id")
	PaymentEntity getPaymentByid(@Param("id") Integer id);
	
	
}
