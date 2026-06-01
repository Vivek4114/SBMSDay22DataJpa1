package com.nit.main.service;

import java.util.Optional;

import com.nit.main.entity.HotelReservation;

public interface IHotelService {	
	void addReservation(HotelReservation reservation);
	Iterable<HotelReservation>  getAllReservation();
	Optional<HotelReservation> findReservationById(Long id);

}
