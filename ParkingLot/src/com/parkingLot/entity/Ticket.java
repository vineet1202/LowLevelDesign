package com.parkingLot.entity;

import java.time.LocalDateTime;

import com.parkingLot.ParkingLot.ParkingLevel;

public class Ticket {
	Vehicle vehicle;
	ParkingLevel level;
	ParkingSpot spot;
	LocalDateTime entryTime;
	
	
	public Ticket(Vehicle vehicle, ParkingLevel level, ParkingSpot spot) {
		super();
		this.vehicle = vehicle;
		this.level = level;
		this.spot = spot;
		this.entryTime = LocalDateTime.now();
	}
	
	public Vehicle getVehicle() {
		return vehicle;
	}
	public ParkingLevel getLevel() {
		return level;
	}
	public ParkingSpot getSpot() {
		return spot;
	}
	public LocalDateTime getEntryTime() {
		return entryTime;
	}
	
	
}
