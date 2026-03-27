package com.xavier.ParkingLotSystem;

public class ParkingSpot {
    private int spotId;
    private vehicleType type;
    private boolean occupied;


    ParkingSpot(int spotId,vehicleType type){
        this.spotId=spotId;
        this.type=type;
        occupied=false;


    }

    public int getSpotId() {
        return spotId;
    }

    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }

    public vehicleType getType() {
        return type;
    }

    public void setType(vehicleType type) {
        this.type = type;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
    public void park(){

        occupied=true;
    }
    public void unPark(){
        occupied=false;
    }



}
