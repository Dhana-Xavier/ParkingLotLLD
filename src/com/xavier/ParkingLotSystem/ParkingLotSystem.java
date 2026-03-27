package com.xavier.ParkingLotSystem;

import java.util.HashMap;

public class ParkingLotSystem {
    ParkingLotSystem(){

    };
    HashMap<String,User>users=new HashMap<>();
    HashMap<Integer,ParkingFloor>floors=new HashMap<>();
    HashMap<Integer,ParkingTicket>tickets=new HashMap<>();


    // customers
    void addUser(String name,User user){
        users.put(name,user);
    }

    User getUser(String name){
        return users.get(name);
    }
    //Add Floor
    void addFloor(int floorNo){
        if(floors.containsKey(floorNo)){
            System.out.println("Floor Already Exists !!");
            return;
        }
        ParkingFloor floor=new ParkingFloor(floorNo);
        floors.put(floorNo,floor);

    }
    ParkingFloor getFloor(int floorNo){
        return floors.get(floorNo);
    }

    void viewFloor(){
        if(floors.isEmpty()){
            System.out.println("No floor Allocated");
        }
        System.out.println("************************");
        for(ParkingFloor f:floors.values()){
            System.out.println("Floor Number :"+f.getFloorNumber());
            if(f.getSpots().isEmpty()){
                System.out.println("No spot in this floor");
            }
            else{
            for(ParkingSpot spot :f.getSpots()) {
                System.out.println("Spot Id" + spot.getSpotId());
                System.out.println("Vehicle Type :" + spot.getType());
                if (spot.isOccupied()) {
                    System.out.println("Status : Occupied");
                } else {
                    System.out.println("Status : Free");
                }
            }
            }
            System.out.println("************************");
        }
    }

    void viewSpots() {
        for (ParkingFloor f : floors.values()) {
            for (ParkingSpot spot : f.getSpots()) {
                String status = spot.isOccupied() ? "Occupied" : "Free";
                System.out.println("Floor: " + f.getFloorNumber() + " | Spot: " + spot.getSpotId() + " | Type: " + spot.getType() +" | Status: " + status  );
            }
        }
    }

    void viewAvailableSpots(vehicleType type){
        if(floors.isEmpty()){
            System.out.println("No available Slots");
        }
        for(ParkingFloor f:floors.values()){
            for(ParkingSpot spot : f.getSpots()){
                if(!spot.isOccupied() && spot.getType()==type){
                    System.out.println("Floor: " + f.getFloorNumber() + " | Spot: " + spot.getSpotId() + " | Type: " + spot.getType() +" | Status: Free"   );
                }
            }
        }
    }
    ParkingSpot availableSpot(vehicleType type){

        for(ParkingFloor f:floors.values()){
            for(ParkingSpot spot : f.getSpots()){
                if(!spot.isOccupied() && spot.getType()==type){
                    return spot;
                }
            }
        }
        return null;
    }

    ParkingSpot parkVehicle(vehicleType type){
        for(ParkingFloor f : floors.values()){
            for(ParkingSpot spot : f.getSpots()){
                if(!spot.isOccupied() && spot.getType() == type){
                    spot.park();
                    return spot;
                }
            }
        }
        return null;
    }

    void unParkVehicle(int ticketId){
        ParkingTicket ticket = tickets.get(ticketId);

        if(ticket == null){
            System.out.println("Invalid ticket!!");
            return;
        }

        long exitTime = System.currentTimeMillis();
        ticket.setExitTime(exitTime);

        ParkingSpot spot = ticket.getSpot();
        spot.unPark();

        long duration = ticket.getDuration();
        long minutes = duration / (1000 * 60);

        double fee = calculateFee(ticket);

        tickets.remove(ticketId);

        System.out.println("Vehicle Unparked Successfully");
        System.out.println("Time parked: " + minutes + " Minutes");
        System.out.println("Total Fee: Rs." + fee);
    }



 ParkingTicket generateTicket(int ticketId,User user,ParkingSpot spot){
        ParkingTicket ticket=new ParkingTicket(ticketId,user.getVehicle(),spot);
        System.out.println("Ticket Id :"+ticket.getTicketId());
        System.out.println("Spot :"+spot.getSpotId());
        tickets.put(ticketId,ticket);

        return ticket;

 }

    double calculateFee(ParkingTicket ticket){
        long duration = ticket.getDuration();
        long minutes = duration / (1000 * 60);

        if(minutes == 0){
            minutes = 1;
        }

        double hours = Math.ceil(minutes / 60.0);
        if(hours<1){
            hours=1;
        }

        vehicleType type = ticket.getVehicle().getType();

        if(type == vehicleType.BIKE){
            return hours * 10;
        }
        else if(type == vehicleType.CAR){
            return hours * 20;
        }
        else{
            return hours * 30;
        }
    }



}
