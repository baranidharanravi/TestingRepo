package com.rvz.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rvz.app.model.BusBooking;

@Repository
public interface BusBookingRepo  extends JpaRepository<BusBooking,Integer>{

}
