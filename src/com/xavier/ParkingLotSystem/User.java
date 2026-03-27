package com.xavier.ParkingLotSystem;

public class User {
    private int userId;
    private String name;
    private Vehicle vehicle;



    public User(int userId, String name, Vehicle vehicle) {
        this.userId = userId;
        this.name = name;
        this.vehicle=vehicle;

    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }


}
