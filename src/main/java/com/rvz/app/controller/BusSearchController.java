	package com.rvz.app.controller;
	
	import java.util.List;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.CrossOrigin;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;
	
	import com.rvz.app.model.Bus;
	import com.rvz.app.model.BusSearch;
	import com.rvz.app.service.BusSearchService;
	
	@RestController
	@CrossOrigin(origins = "http://localhost:5173")
	@RequestMapping("/Bus/HomePage")
	public class BusSearchController {
		
		@Autowired
		private BusSearchService busSearchService;
	
		@PostMapping
		public List<Bus> searchTrip(@RequestBody BusSearch details)
		{
			return busSearchService.searchTrip(details); 
		}
		
	}
