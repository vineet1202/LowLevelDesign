package com.parkingLot.ParkingLot;

import java.util.List;

import com.parkingLot.entity.ParkingSpot;
import com.parkingLot.entity.Ticket;
import com.parkingLot.entity.Vehicle;
import com.parkingLot.pricing.CostComputation;

public class ParkingBuilding {
	List<ParkingLevel> levels;
	
	public ParkingBuilding(List<ParkingLevel> levels, CostComputation costComputation) {
		this.levels = levels;
	}
	
	Ticket allocate(Vehicle vehicle) {
		//iterate through all the parking levels
		//check if any parking level has a free spot available
		//call park() of Level 
		//if the spot returned is not null - create ticket and return 
		for(ParkingLevel level : levels) {
			if(level.hasAvailibility(vehicle.getVehicleType())) {
				ParkingSpot spot = level.park(vehicle.getVehicleType());
				if(spot!=null) {
					Ticket ticket = new Ticket(vehicle, level, spot);
					System.out.println("Parking allocated at level : " + level.getLevelNumber() 
					+"spot : " + spot.getSpotId());
					return ticket;
				}
			}
		}
		throw new RuntimeException("Parking full");	
	}
	
	void releaseTicket(Ticket ticket) {
		ticket.getLevel().unPark(ticket.getVehicle().getVehicleType(), ticket.getSpot());
	}
}
