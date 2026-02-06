package com.parkingLot.ParkingLot;

import java.util.Map;

import com.parkingLot.entity.ParkingSpot;
import com.parkingLot.entity.VehicleType;
import com.parkingLot.spotManagers.ParkingSpotManager;

public class ParkingLevel {
	int levelNo;
	Map<VehicleType, ParkingSpotManager> managers;
	
	public ParkingLevel(int levelNumber,
            Map<VehicleType, ParkingSpotManager> managers) {
		this.levelNo = levelNumber;
		this.managers = managers;
	}
	
	public boolean hasAvailibility(VehicleType type) {
		ParkingSpotManager manager = managers.get(type);
		return manager!=null && manager.hasFreeSpot();
	}
	
	public ParkingSpot park(VehicleType type) {
		ParkingSpotManager mgr = managers.get(type);
		if(mgr==null) {
			throw new IllegalArgumentException("No Manager found for vehicle " + type);
		}
		return mgr.park();
	}
	
	public void unPark(VehicleType type, ParkingSpot spot) {
        ParkingSpotManager manager = managers.get(type);
        if (manager != null) {
            manager.unPark(spot);
        }
    }

    public int getLevelNumber() {
        return levelNo;
    }



	
}
