package com.nit.main.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HotelReservation {
	
	@Id
	Long id;
	String customerName;
	String roomType;
	LocalDate checkInDate;
	LocalDate checkOutDate;
	double price;

}
