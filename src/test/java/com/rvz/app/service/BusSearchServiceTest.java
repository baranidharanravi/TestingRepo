package com.rvz.app.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.rvz.app.model.Bus;
import com.rvz.app.model.BusSearch;
import com.rvz.app.repo.BusSearchRepo;

class BusSearchServiceTest {

	@Test
	void searchTrip_returnsBusList() {
		BusSearchRepo mockRepo = Mockito.mock(BusSearchRepo.class);
		BusSearchService service = new BusSearchService();
		service.busSearchRepo = mockRepo;

		BusSearch search = new BusSearch();
		search.setBusSourcePlace("Chennai");
		search.setDestinationPlace("Bangalore");

		Bus bus = new Bus();
		bus.setBusId(1);
		bus.setBusName("Express Line");

		Mockito.when(mockRepo.findByBusSourcePlaceIgnoreCaseAndDestinationPlaceIgnoreCase("Chennai", "Bangalore"))
				.thenReturn(List.of(bus));

		List<Bus> result = service.searchTrip(search);

		assertEquals(1, result.size());
		assertEquals("Express Line", result.get(0).getBusName());
	}
	@Test
	void searchTrip_returnsBusList1() {
		BusSearchRepo mockRepo = Mockito.mock(BusSearchRepo.class);
		BusSearchService service = new BusSearchService();
		service.busSearchRepo = mockRepo;

		BusSearch search = new BusSearch();
		search.setBusSourcePlace("Chennai");
		search.setDestinationPlace("Tindivanam");

		Bus bus = new Bus();
		bus.setBusId(2);
		bus.setBusName("Express Line");

		Mockito.when(mockRepo.findByBusSourcePlaceIgnoreCaseAndDestinationPlaceIgnoreCase("Chennai", "Tindivanam"))
				.thenReturn(List.of(bus));

		List<Bus> result = service.searchTrip(search);

		assertEquals(1, result.size());
		assertEquals("Express Line", result.get(0).getBusName());
	}
	@Test
	void searchTrip_returnsBusList2() {
		BusSearchRepo mockRepo = Mockito.mock(BusSearchRepo.class);
		BusSearchService service = new BusSearchService();
		service.busSearchRepo = mockRepo;

		BusSearch search = new BusSearch();
		search.setBusSourcePlace("Chennai");
		search.setDestinationPlace("Coimbatore");

		Bus bus = new Bus();
		bus.setBusId(3);
		bus.setBusName("Express Line");

		Mockito.when(mockRepo.findByBusSourcePlaceIgnoreCaseAndDestinationPlaceIgnoreCase("Chennai", "Tindivanam"))
				.thenReturn(List.of(bus));

		List<Bus> result = service.searchTrip(search);

		assertEquals(1, result.size());
		assertEquals("Express Line", result.get(0).getBusName());
	}
}
