package com.traffic.model;

public class Vehicle {
    private String ownerName;
    private String vehicleNumber;

    public Vehicle(String ownerName, String vehicleNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
    }

    public String getOwnerName() { return ownerName; }
    public String getVehicleNumber() { return vehicleNumber; }
}