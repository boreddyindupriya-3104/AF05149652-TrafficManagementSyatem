package com.traffic.model;

public class Violation {
    private int vehicleId;
    private String type;
    private double fine;

    public Violation(int vehicleId, String type, double fine) {
        this.vehicleId = vehicleId;
        this.type = type;
        this.fine = fine;
    }

    public int getVehicleId() { return vehicleId; }
    public String getType() { return type; }
    public double getFine() { return fine; }
}