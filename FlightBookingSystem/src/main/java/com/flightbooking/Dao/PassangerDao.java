package com.flightbooking.Dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Entity.PassangerEntity;
import com.flightbooking.Repository.FlightRepository;
import com.flightbooking.Repository.PassangerRepositorty;

@Repository
public class PassangerDao {
	@Autowired
	private PassangerRepositorty passangerrepository;
	
	public PassangerEntity addPassanger(PassangerEntity passanger) {
		return passangerrepository.save(passanger);
	}
	
	public List<PassangerEntity> getAllPassenger() {
		return passangerrepository.findAll();
	}
	
	public Optional<PassangerEntity> findById(Integer id) {
		return passangerrepository.findById(id);
	}
	
	public Optional<PassangerEntity> updatePassanger(Integer id){
		return passangerrepository.findById(id);
	}
	
	public Optional<PassangerEntity> findBycontactNumber(Long contactNumber){
		return passangerrepository.findBycontactNumber(contactNumber);
	}
	
	public Page<PassangerEntity> getpassangerByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		return passangerrepository.findAll(PageRequest.of(pageNumber,pageSize, Sort.by(field).ascending()));
	}
}
