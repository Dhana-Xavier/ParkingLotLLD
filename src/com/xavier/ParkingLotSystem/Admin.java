package com.xavier.ParkingLotSystem;

public class Admin {
    private int adminId;
    private String adName;
    private String password;

    Admin(int adminId,String adName,String password){
        this.adminId=adminId;
        this.adName=adName;
        this.password=password;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getAdName() {
        return adName;
    }

    public void setAdName(String adName) {
        this.adName = adName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
