package com.parkingLot.spotManagers;

import java.util.List;

import com.parkingLot.LookupStrategy.ParkingSpotLookupStrategy;
import com.parkingLot.entity.ParkingSpot;

public class TwoWheelerSpotManager extends ParkingSpotManager{
	public  TwoWheelerSpotManager(List<ParkingSpot> spots, ParkingSpotLookupStrategy strategy) {
        super(spots, strategy);
    }

}
