package com.parkingLot.ParkingLot;

import com.parkingLot.entity.Ticket;
import com.parkingLot.entity.Vehicle;

public class EntranceGate {
	
	public Ticket enter(ParkingBuilding building, Vehicle vehicle) {
		return building.allocate(vehicle);
	}
}
