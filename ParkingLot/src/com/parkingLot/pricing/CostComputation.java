package com.parkingLot.pricing;

import com.parkingLot.entity.Ticket;

public class CostComputation {
	
	PricingStrategy pricingStrategy;

	public CostComputation(PricingStrategy pricingStrategy) {
		this.pricingStrategy = pricingStrategy;
	}
	
	public double compute(Ticket ticket) {
		return pricingStrategy.calculate(ticket);
	}
	
	
}
