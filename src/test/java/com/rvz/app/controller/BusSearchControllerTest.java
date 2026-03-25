package com.rvz.app.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.rvz.app.model.Bus;
import com.rvz.app.model.BusSearch;
import com.rvz.app.service.BusSearchService;

@WebMvcTest(BusSearchController.class)
class BusSearchControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private BusSearchService busSearchService;

	@Test
	void searchTrip_returnsListOfBuses() throws Exception {
		Bus bus = new Bus();
		bus.setBusId(1);
		bus.setBusName("Express Line");
		bus.setBusDate("2026-03-15");
		bus.setBusSourcePlace("Chennai");
		bus.setDestinationPlace("Bangalore");
		bus.setBusTiming("10:30 AM");
		bus.setBusDropTiming("14:00 PM");

		Mockito.when(busSearchService.searchTrip(Mockito.any(BusSearch.class))).thenReturn(List.of(bus));

		mockMvc.perform(post("/Bus/HomePage").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "busSourcePlace": "Chennai",
				  "destinationPlace": "Bangalore"
				}
				""")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].busId").value(1)).andExpect(jsonPath("$[0].busName").value("Express Line"))
				.andExpect(jsonPath("$[0].busSourcePlace").value("Chennai"))
				.andExpect(jsonPath("$[0].destinationPlace").value("Bangalore"));
	}
	@Test
	void searchTrip_returnsListOfBuses1() throws Exception {
		Bus bus = new Bus();
		bus.setBusId(2);
		bus.setBusName("YBM");
		bus.setBusDate("2026-03-15");
		bus.setBusSourcePlace("Chennai");
		bus.setDestinationPlace("Bangalore");
		bus.setBusTiming("10:00 AM");
		bus.setBusDropTiming("13:00 PM");

		Mockito.when(busSearchService.searchTrip(Mockito.any(BusSearch.class))).thenReturn(List.of(bus));

		mockMvc.perform(post("/Bus/HomePage").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "busSourcePlace": "Chennai",
				  "destinationPlace": "Bangalore"
				}
				""")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].busId").value(2)).andExpect(jsonPath("$[0].busName").value("YBM"))
				.andExpect(jsonPath("$[0].busSourcePlace").value("Chennai"))
				.andExpect(jsonPath("$[0].destinationPlace").value("Bangalore"));
	}
}
