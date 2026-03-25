package com.rvz.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.app.model.BusBooking;
import com.rvz.app.repo.BusBookingRepo;

@Service
public class BusBookingService {

	
	@Autowired 
	public BusBookingRepo busBookingRepo;
	
	public String addTrip(BusBooking details) {
		BusBooking saved=busBookingRepo.save(details);
		if(saved!=null)
		{
			return "Bus Booked with Id: "+details.getTripId()+" Date: "+details.getTripDate()+" Timing "+details.getTripTiming();
		}
		else
		{
			return "Can't Book the bus";
		}
	}

}
