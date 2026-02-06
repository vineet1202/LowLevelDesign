package com.parkingLot.spotManagers;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

import com.parkingLot.LookupStrategy.ParkingSpotLookupStrategy;
import com.parkingLot.entity.ParkingSpot;

public abstract class ParkingSpotManager {
	List<ParkingSpot> spots;
	ParkingSpotLookupStrategy strategy;
	ReentrantLock lock = new ReentrantLock(true);
	
	ParkingSpotManager(List<ParkingSpot> spots, ParkingSpotLookupStrategy strategy){
		this.spots = spots;
		this.strategy = strategy;
	}
	
	public ParkingSpot park() {
		lock.lock();
		try {
			ParkingSpot spot = strategy.selectSpot(spots);
			if(spot==null) {
				return null;
			}
			spot.occupySpot();
			return spot;
		}
		finally {
			lock.unlock();
		}
	}
	
	public void unPark(ParkingSpot spot) {
		lock.lock();
		try {
			spot.releaseSpot();
		}
		finally {
			lock.unlock();
		}
	}
	
	public boolean hasFreeSpot() {
		lock.lock();
		try {
			return spots.stream().anyMatch(spot -> spot.isSpotFree());
		} finally {
			lock.unlock();
		}
	}
}
