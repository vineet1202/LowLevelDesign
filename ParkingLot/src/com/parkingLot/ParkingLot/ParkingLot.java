package com.parkingLot.ParkingLot;

import com.parkingLot.entity.Ticket;
import com.parkingLot.entity.Vehicle;
import com.parkingLot.payment.Payment;

public class ParkingLot {
	ParkingBuilding building;
	EntranceGate entranceGate;
	ExitGate exitGate;
	
	public ParkingLot(ParkingBuilding buidling, EntranceGate entranceGate, ExitGate exitGate) {
		super();
		this.building = buidling;
		this.entranceGate = entranceGate;
		this.exitGate = exitGate;
	}
	
	public Ticket vehicleArrives(Vehicle vehicle) {
		return entranceGate.enter(building, vehicle);
	}
	
	public void vehicleExits(Ticket ticket, Payment payment) {
		exitGate.completeExit(building, ticket, payment);
	}
	
	
}
