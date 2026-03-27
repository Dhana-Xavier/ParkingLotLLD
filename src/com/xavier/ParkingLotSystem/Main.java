package com.xavier.ParkingLotSystem;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int adminCode=111;
        int aId=0;
        int uId=0;
        int spotId=0;
        int ticketId=0;
        ParkingLotSystem ps=new ParkingLotSystem();
        HashMap<String,Admin>admins=new HashMap<>();


        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to Parking");
        while(true){
            System.out.println("1.Admin");
            System.out.println("2.User");
            System.out.println("3.Exit");
            int choice=sc.nextInt();
            switch (choice){
                case 1:{
                    System.out.println("1.Login");
                    System.out.println("2.SignUp");
                    System.out.println("3.Exit");
                    int option=sc.nextInt();
                    switch (option){
                        case 1:{
                            System.out.println("Enter Admin Name");
                            String name=sc.next();
                            System.out.println("Enter PassWord");
                            String pass=sc.next();
                            if(!admins.containsKey(name)) {
                                System.out.println("Name or pass incorrect");
                                break;
                            }

                             if(admins.containsKey(name) && (pass.equals(admins.get(name).getPassword()))) {
                                 boolean logged = true;
                                 while (logged) {
                                     System.out.println("1. Add Parking Floor");
                                     System.out.println("2. Add Parking Spot");
                                     System.out.println("3. View Floor");
                                     System.out.println("4. View Spot");
                                     System.out.println("5.exit");
                                     int opt = sc.nextInt();
                                     switch (opt) {
                                         case 1: {
                                             System.out.println("Enter Floor Number to add");
                                             int floorNo=sc.nextInt();
                                             ps.addFloor(floorNo);

                                             break;
                                         }
                                         case 2: {
                                             spotId++;
                                             System.out.println("Enter Vehicle type that can park here ");
                                             System.out.println(" 1.Bike \n 2.Car  \n 3.van" );
                                             int n=sc.nextInt();
                                             vehicleType type;
                                             if(n==1){
                                                 type=vehicleType.BIKE;
                                             }
                                             else if(n==2){
                                                 type=vehicleType.CAR;
                                             }
                                             else{
                                                 type=vehicleType.VAN;
                                             }
                                             ParkingSpot spot=new ParkingSpot(spotId,type);
                                             System.out.println("Enter the Flood to add Spot");
                                             int floorNo=sc.nextInt();

                                             ParkingFloor floor=ps.getFloor(floorNo);
                                             if(floor==null){
                                                 System.out.println("No such Floor.Add floor First");
                                             }
                                             else{
                                                 floor.addSpot(spot);
                                                 System.out.println("Spot Added");
                                             }


                                             break;
                                         }
                                         case 3:{
                                             System.out.println("----------------Floor Details-------------");
                                             ps.viewFloor();
                                             break;
                                         }
                                         case 4:{
                                             ps.viewSpots();
                                             break;
                                         }
                                         case 5: {
                                             logged = false;
                                             break;
                                         }
                                         default: {
                                             System.out.println("Enter Valid choice");
                                             break;
                                         }
                                     }
                                 }
                             }


                            break;
                        }
                        case 2:{
                            System.out.println("Enter Admin access Code");
                            int code=sc.nextInt();
                            if(code==adminCode){
                                aId++;
                                System.out.println("    Signup    " );
                                System.out.println("Enter Admin Name");
                                String name=sc.next();
                                System.out.println("Enter Password");
                                String pass=sc.next();
                                Admin admin=new Admin(aId,name,pass);
                                admins.put(name,admin);
                                break;



                            }
                            else{
                                System.out.println("Admin code is wrong");
                            }
                            break;
                        }
                        case 3:{
                            return;
                        }
                        default :{
                            System.out.println("Enter Valid choice");
                            break;
                        }
                    }
                    break;
                }
                case 2:{
                    System.out.println("Welcome User");
                    System.out.println("1.Login");
                    System.out.println("2.Signup");
                    System.out.println("3.Exit");

                    int option = sc.nextInt();
                    switch (option){
                        case 1:{
                            System.out.println("Enter UserName");
                            String name=sc.next();
                            User user=ps.getUser(name);
                            if(user==null){
                                System.out.println("No such User");
                                break;
                            }
                            boolean loggedIn=true;
                            while (loggedIn){
                                System.out.println("<-----User Menu---->");
                                System.out.println("1.View Available Spots");
                                System.out.println("2.Park Vehicle");
                                System.out.println("3.Unpark Vehicle");
                                System.out.println("4.Exit");
                                int opt=sc.nextInt();
                                switch (opt){
                                    case 1:{
                                        System.out.println("Enter Vehicle type");
                                        System.out.println(" 1.Bike \n 2.Car  \n 3.van" );
                                        int n=sc.nextInt();
                                        vehicleType type;
                                        if(n==1){
                                            type=vehicleType.BIKE;
                                        }
                                        else if(n==2){
                                            type=vehicleType.CAR;
                                        }
                                        else{
                                            type=vehicleType.VAN;
                                        }
                                        System.out.println("----------Available Spots----------");
                                        ps.viewAvailableSpots(type);
                                        break;
                                    }
                                    case 2:{
                                        vehicleType type=user.getVehicle().getType();
                                        ParkingSpot spot=ps.parkVehicle(type);

                                        if(spot==null){
                                            System.out.println("No spot Available");
                                            break;
                                        }
                                        ticketId++;

                                        ParkingTicket ticket=ps.generateTicket(ticketId,user,spot);


                                        break;
                                    }
                                    case 3:{
                                        System.out.println("Enter TicketId");
                                        int tId=sc.nextInt();
                                        ps.unParkVehicle(tId);
                                        break;

                                    }
                                    case 4:{
                                        loggedIn=false;
                                        break;
                                    }
                                    default :{
                                        System.out.println("Enter Valid Choice");
                                    }
                                }

                            }


                            break;
                        }
                        case 2:{
                            uId++;
                            System.out.println("Enter UserName");
                            String name=sc.next();
                            System.out.println("Enter vehicle Details");
                            System.out.println("Enter vehicle Number");
                            String vehicleNo=sc.next();
                            System.out.println("Enter Vehicle type");
                            System.out.println(" 1.Bike \n 2.Car  \n 3.van" );
                            int n=sc.nextInt();
                            vehicleType type;
                            if(n==1){
                                type=vehicleType.BIKE;
                            }
                            else if(n==2){
                                type=vehicleType.CAR;
                            }
                            else{
                                type=vehicleType.VAN;
                            }
                            Vehicle vehicle=new Vehicle(vehicleNo,name,type);

                            User u=new User(uId,name,vehicle);
                            ps.addUser(name,u);

                            break;
                        }
                        case 3:{
                            return;
                        }
                        default:{
                            System.out.println("Enter Valid choice ");
                            break;
                        }
                    }



                    break;
                }
                case 3:{
                    return;
                }
                default:{
                    System.out.println("Enter Valid choice");
                    break;
                }
            }


        }
    }
}