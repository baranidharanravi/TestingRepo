package com.rvz.app.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.rvz.app.model.BusBooking;
import com.rvz.app.service.BusBookingService;

@WebMvcTest(BusBookingController.class)
class BusBookingControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private BusBookingService busBookingService;

	@Test
	void addTrip_returnsSuccessMessage() throws Exception {
		Mockito.when(busBookingService.addTrip(Mockito.any(BusBooking.class))).thenReturn("Trip Booked Successfully");
		mockMvc.perform(post("/Bus/Book").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "busName": "Express Line",
				  "tripDate": "2026-03-15",
				  "tripTiming": "10:30 AM",
				  "seatNumber": "2G",
				  "boardingPlace": "Chennai",
				  "droppingPlace": "Bangalore"
				}
				""")).andExpect(status().isOk()).andExpect(content().string("Trip Booked Successfully"));
	}
	@Test
	void addTrip_returnsSuccessMessage1() throws Exception {
		Mockito.when(busBookingService.addTrip(Mockito.any(BusBooking.class))).thenReturn("Trip Booked Successfully");
		mockMvc.perform(post("/Bus/Book").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "busName":"YBM",
				  "tripDate": "2026-03-15",
				  "tripTiming": "10:00 AM",
				  "seatNumber": "6G",
				  "boardingPlace": "Chennai",
				  "droppingPlace": "Coimbatore"
				}
				""")).andExpect(status().isOk()).andExpect(content().string("Trip Booked Successfully"));
	}

}
