package com.flightbooking.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.Entity.PassangerEntity;

public interface PassangerRepositorty extends JpaRepository<PassangerEntity, Integer>{
	Optional<PassangerEntity> findBycontactNumber(Long contactNumber);
	
	
}
