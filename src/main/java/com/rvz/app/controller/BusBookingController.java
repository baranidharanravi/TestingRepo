package com.rvz.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.app.model.BusBooking;
import com.rvz.app.service.BusBookingService;

@RestController
@RequestMapping("/Bus/Book")
@CrossOrigin(origins = "http://localhost:5173")
public class BusBookingController {
	
	@Autowired
	private BusBookingService busBookingService;
	
	@PostMapping
	public String addTrip(@RequestBody BusBooking details)
	{
		return busBookingService.addTrip(details); 
	}

}
