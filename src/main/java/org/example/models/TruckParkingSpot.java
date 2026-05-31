package org.example.models;

public class TruckParkingSpot extends ParkingSpot{


    // Clean, unified constructor
    public TruckParkingSpot(String spotId) {
        super(spotId, VehicleType.TRUCK);
    }
}
