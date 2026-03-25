package com.rvz.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BusBooking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int tripId;
	private String busName;
	private String tripDate;
	private String tripTiming;
	private String seatNumber;
	private String boardingPlace;
	private String droppingPlace;
	public int getTripId() {
		return tripId;
	}
	public void setTripId(int tripId) {
		this.tripId = tripId;
	}
	public String getBusName() {
		return busName;
	}
	public void setBusName(String busName) {
		this.busName = busName;
	}
	public String getTripDate() {
		return tripDate;
	}
	public void setTripDate(String tripDate) {
		this.tripDate = tripDate;
	}
	public String getTripTiming() {
		return tripTiming;
	}
	public void setTripTiming(String tripTiming) {
		this.tripTiming = tripTiming;
	}
	public String getSeatNumber() {
		return seatNumber;
	}
	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}
	public String getBoardingPlace() {
		return boardingPlace;
	}
	public void setBoardingPlace(String boardingPlace) {
		this.boardingPlace = boardingPlace;
	}
	public String getDroppingPlace() {
		return droppingPlace;
	}
	public void setDroppingPlace(String droppingPlace) {
		this.droppingPlace = droppingPlace;
	}

	
}