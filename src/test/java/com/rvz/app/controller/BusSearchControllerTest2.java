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
class BusSearchControllerTest2 {

	@Autowired
	private MockMvc mockmvc;
	@MockitoBean
	private BusSearchService busSearchService;
	
	@Test
	public void testBusSearch() throws Exception
	{
		Bus bus=new Bus();
		bus.setBusId(1);
		bus.setBusSourcePlace("YBM Travels");
		bus.setBusSourcePlace("Chennai");
		bus.setDestinationPlace("Trichy");
		bus.setBusTiming("08.00pm");
		bus.setBusDropTiming("12.00am");
		bus.setBusDate("03/04/2026");
		
		Mockito.when(busSearchService.searchTrip(Mockito.any(BusSearch.class))).thenReturn(List.of(bus));
		mockmvc.perform(post("/Bus/HomePage").contentType(MediaType.APPLICATION_JSON).content("""
				{
				  "busSourcePlace": "Chennai",
				  "destinationPlace": "Trichy"
				}
				""")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$[0].busId").value(1)).andExpect(jsonPath("$[0].busName").value("YMB Travels"))
				.andExpect(jsonPath("$[0].busSourcePlace").value("Chennai"))
				.andExpect(jsonPath("$[0].destinationPlace").value("Trichy"));
		
	}

}
