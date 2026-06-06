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

    public boolean assignVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        System.out.println("🚙 Vehicle " + vehicle.getLicenseNumber() + " assigned to Spot " + this.spotId);
        return true;
    }

    public boolean removeVehicle() {
        this.parkedVehicle = null;
        System.out.println("🌱 Spot " + this.spotId + " is now vacant.");
        return true;
    }

    // Getters and Setters
    public String getSpotId() { return spotId; }
    public VehicleType getSpotType() { return spotType; }
    public boolean isFree() { return isFree; }
    public void setFree(boolean free) { isFree = free; }
}