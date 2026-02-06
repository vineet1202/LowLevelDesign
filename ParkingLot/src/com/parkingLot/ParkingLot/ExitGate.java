package com.parkingLot.ParkingLot;

import com.parkingLot.entity.Ticket;
import com.parkingLot.payment.Payment;
import com.parkingLot.pricing.CostComputation;

public class ExitGate {
	CostComputation costComputation;

	public ExitGate(CostComputation costComputation) {
		this.costComputation = costComputation;
	}
	
	public void completeExit(ParkingBuilding building, Ticket ticket, Payment payment) {
		
		double amount = calculatePrice(ticket);
		
		boolean success = payment.pay(amount);
		
		if(!success) {
			throw new RuntimeException("Payment failed. Exit Denied");
		}
		
		building.releaseTicket(ticket);
		System.out.println("Exit completed");
		
	}
	
	private double calculatePrice(Ticket ticket) {
		return costComputation.compute(ticket);
	}
	
}
