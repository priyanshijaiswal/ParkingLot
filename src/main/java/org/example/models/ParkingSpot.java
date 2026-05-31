package org.example.models;

public abstract class ParkingSpot {
    private String spotId;
    private VehicleType spotType;
    private boolean isFree;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, VehicleType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.isFree = true;
    }



    public boolean assignVehicle(Vehicle vehicle){
        if(!this.isFree) return false;
        this.parkedVehicle=vehicle;
        this.setFree(false);
        System.out.println("Vehicle assigned");
        return true;
    }

    public boolean removeVehicle(){
        if(this.isFree()) return false;
        this.parkedVehicle=null;
        this.setFree(true);
        System.out.println("Vehicle removed");
        return true;
    }

    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public VehicleType getSpotType() {
        return spotType;
    }

    public void setSpotType(VehicleType spotType) {
        this.spotType = spotType;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setFree(boolean free) {
        isFree = free;
    }
}
