package com.rvz.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bus {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int busId;
	private String busName;
	private String busDate;
	private String busSourcePlace;
	private String destinationPlace;
	private String busTiming;
	private String busDropTiming;
	
	public String getBusDropTiming() {
		return busDropTiming;
	}
	public void setBusDropTiming(String busDropTiming) {
		this.busDropTiming = busDropTiming;
	}
	public int getBusId() {
		return busId;
	}
	public void setBusId(int busId) {
		this.busId = busId;
	}
	public String getBusName() {
		return busName;
	}
	public void setBusName(String busName) {
		this.busName = busName;
	}
	public String getBusDate() {
		return busDate;
	}
	public void setBusDate(String busDate) {
		this.busDate = busDate;
	}
	public String getBusSourcePlace() {
		return busSourcePlace;
	}
	public void setBusSourcePlace(String busSourcePlace) {
		this.busSourcePlace = busSourcePlace;
	}
	public String getDestinationPlace() {
		return destinationPlace;
	}
	public void setDestinationPlace(String destinationPlace) {
		this.destinationPlace = destinationPlace;
	}
	public String getBusTiming() {
		return busTiming;
	}
	public void setBusTiming(String busTiming) {
		this.busTiming = busTiming;
	}
	
}
