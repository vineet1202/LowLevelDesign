package com.parkingLot.spotManagers;

import java.util.List;

import com.parkingLot.LookupStrategy.ParkingSpotLookupStrategy;
import com.parkingLot.entity.ParkingSpot;

public class FourWheelerSpotManager extends ParkingSpotManager{
	public FourWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookupStrategy strategy) {
        super(spots, strategy);
    }
}
