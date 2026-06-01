package com.nit.main.runner;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.main.entity.HotelReservation;
import com.nit.main.controller.HotelControl;
@Component
public class HotelCLRcls implements CommandLineRunner {

	@Autowired
	HotelControl control;

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Long id = (long) (Math.random() * 1000);
		System.out.println("Enter the Customer Name");
		String custName = sc.nextLine();
		System.out.println("Enter the Room Type");
		String typeRoom = sc.nextLine();

		LocalDate ldate = LocalDate.now();
		LocalDate oDate = LocalDate.now();

		System.out.println("Enter the Price : ");
		double price = Double.parseDouble(sc.nextLine());

		HotelReservation reservation = new HotelReservation(id, custName, typeRoom, ldate, oDate, price);

		control.addRese(reservation);

		System.out.println("============================================");

		System.out.println("All Resservation is");
		
		control.getReservationAll();

		System.out.println("=============================================");
		long id1 = Long.parseLong(sc.nextLine());
		control.findByIdReservation(id1);

	}

}
