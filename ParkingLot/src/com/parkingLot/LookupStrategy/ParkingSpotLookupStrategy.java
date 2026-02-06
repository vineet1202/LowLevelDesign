package com.parkingLot.LookupStrategy;

import java.util.List;

import com.parkingLot.entity.ParkingSpot;

public interface ParkingSpotLookupStrategy {
	ParkingSpot selectSpot(List<ParkingSpot> spots);
}
