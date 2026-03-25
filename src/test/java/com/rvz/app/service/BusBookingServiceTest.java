package com.rvz.app.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.rvz.app.model.BusBooking;
import com.rvz.app.repo.BusBookingRepo;

class BusBookingServiceTest {

	@Test
	void addTrip_success() {
		BusBookingRepo mockRepo = Mockito.mock(BusBookingRepo.class);
		BusBookingService service = new BusBookingService();
		service.busBookingRepo = mockRepo;

		BusBooking booking = new BusBooking();
		booking.setTripId(1);
		booking.setTripDate("2026-03-15");
		booking.setTripTiming("10:30 AM");

		Mockito.when(mockRepo.save(booking)).thenReturn(booking);

		String result = service.addTrip(booking);

		assertEquals("Bus Booked with Id: 1 Date: 2026-03-15 Timing 10:30 AM", result);
	}

	@Test
	void addTrip_success1() {
		BusBookingRepo mockRepo = Mockito.mock(BusBookingRepo.class);
		BusBookingService service = new BusBookingService();
		service.busBookingRepo = mockRepo;

		BusBooking booking = new BusBooking();
		booking.setTripId(2);
		booking.setTripDate("2026-05-19");
		booking.setTripTiming("10:00 PM");

		Mockito.when(mockRepo.save(booking)).thenReturn(booking);

		String result = service.addTrip(booking);

		assertEquals("Bus Booked with Id: 2 Date: 2026-05-19 Timing 10:00 PM", result);
	}
}
