package com.nit.main.service;

import org.springframework.data.repository.CrudRepository;

import com.nit.main.entity.HotelReservation;


public interface HotelReservationRepository extends CrudRepository<HotelReservation, Long> {

	
}
