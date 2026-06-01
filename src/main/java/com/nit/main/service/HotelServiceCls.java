package com.nit.main.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.main.entity.HotelReservation;

@Service
public class HotelServiceCls implements IHotelService {

	@Autowired
	HotelReservationRepository reser;

	@Override
	public void addReservation(HotelReservation reservation) {
		reser.save(reservation);

	}

	@Override
	public Iterable<HotelReservation> getAllReservation() {

		return reser.findAll() ;
	}

	@Override
	public Optional<HotelReservation> findReservationById(Long id) {

		return reser.findById(id);
	}

}
