package com.parkingLot.entity;

public class Vehicle {
	String vehicleNo;
	VehicleType vehicleType;
	
	public Vehicle(String vehicleNo, VehicleType vehicleType) {
		super();
		this.vehicleNo = vehicleNo;
		this.vehicleType = vehicleType;
	}
	public String getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	public VehicleType getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(VehicleType vehicleType) {
		this.vehicleType = vehicleType;
	}
	
}
