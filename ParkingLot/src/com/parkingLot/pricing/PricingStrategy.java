package com.parkingLot.pricing;

import com.parkingLot.entity.Ticket;

public interface PricingStrategy {
	
	double calculate(Ticket ticket);
}
