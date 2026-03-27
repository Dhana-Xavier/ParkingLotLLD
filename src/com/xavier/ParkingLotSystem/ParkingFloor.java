package com.xavier.ParkingLotSystem;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private int floorNo;
    private List<ParkingSpot> spots;

    public ParkingFloor(int floorNo) {
        this.floorNo = floorNo;
        this.spots = new ArrayList<>();
    }

    public int getFloorNumber() {
        return floorNo;
    }

    public void setFloorNumber(int floorNo) {
        this.floorNo = floorNo;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }

    public void setSpots(List<ParkingSpot> spots) {
        this.spots = spots;
    }

    public void addSpot(ParkingSpot spot){
        spots.add(spot);
    }

}
