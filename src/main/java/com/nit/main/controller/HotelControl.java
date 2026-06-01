
package com.nit.main.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.main.entity.HotelReservation;
import com.nit.main.service.HotelServiceCls;

@Controller
public class HotelControl {

	@Autowired
	HotelServiceCls service;

	public void addRese(HotelReservation reseervation) {
		service.addReservation(reseervation);
	}

	public Iterable<HotelReservation> getReservationAll() {
		return service.getAllReservation();
	}

	public Optional<HotelReservation> findByIdReservation(Long id) {
		return service.findReservationById(id);
	}

}
