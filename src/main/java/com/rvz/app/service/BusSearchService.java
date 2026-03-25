package com.rvz.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.app.model.Bus;
import com.rvz.app.model.BusSearch;
import com.rvz.app.repo.BusSearchRepo;

@Service
public class BusSearchService {
	@Autowired 
	BusSearchRepo busSearchRepo;
	

	public List<Bus> searchTrip(BusSearch details) {
		
		String boardingPlace=details.getBusSourcePlace();
		String droppingPlace=details.getDestinationPlace();
		List<Bus> tripDetails=busSearchRepo.findByBusSourcePlaceIgnoreCaseAndDestinationPlaceIgnoreCase(boardingPlace,droppingPlace);
		return tripDetails;
	}

	

}
