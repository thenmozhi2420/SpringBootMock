package com.Ride.RidePricingSystem.Entity;

import java.util.List;

public class RideResponse {

	private int totalRides;
	private double totalfare;
	private List<Ride> surgeRides;
	public RideResponse(int totalRides, double totalfare, List<Ride> surgeRides) {
		
		this.totalRides = totalRides;
		this.totalfare = totalfare;
		this.surgeRides = surgeRides;
	}
	public int getTotalRides() {
		return totalRides;
	}
	public void setTotalRides(int totalRides) {
		this.totalRides = totalRides;
	}
	public double getTotalfare() {
		return totalfare;
	}
	public void setTotalfare(double totalfare) {
		this.totalfare = totalfare;
	}
	public List<Ride> getSurgeRides() {
		return surgeRides;
	}
	public void setSurgeRides(List<Ride> surgeRides) {
		this.surgeRides = surgeRides;
	}
	
}
