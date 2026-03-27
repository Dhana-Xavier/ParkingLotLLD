package com.xavier.ParkingLotSystem;

public class Vehicle {
    private String vehicleId;
    private String owner;
    private vehicleType type;

    public Vehicle(String vehicleId, String owner, vehicleType type) {
        this.vehicleId = vehicleId;
        this.owner = owner;
        this.type = type;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public vehicleType getType() {
        return type;
    }

    public void setType(vehicleType type) {
        this.type = type;
    }
}
