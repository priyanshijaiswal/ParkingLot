package org.example.models;

public class BikeParkingSpot extends ParkingSpot{

    public BikeParkingSpot(String spotId) {
        super(spotId, VehicleType.BIKE);
    }
}
