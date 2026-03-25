package com.rvz.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.app.model.Bus;
@Repository
public interface BusSearchRepo  extends JpaRepository<Bus, Integer>{

	List<Bus> findByBusSourcePlaceIgnoreCaseAndDestinationPlaceIgnoreCase(String boardingPlace, String droppingPlace);

}
